# HSE Plugin for iDempiere

**Health, Safety, and Environment (HSE)** terintegrasi pada **iDempiere ERP**. Plugin ini dirancang bukan sekadar sebagai digitalisasi formulir manual, melainkan sebagai sistem pengendalian risiko keselamatan kerja, pemantauan aktivitas operasional, pelaporan kejadian, dan pengambilan keputusan manajemen berbasis data HSE secara *real-time*.

Seluruh aktivitas HSE saling terhubung dan memiliki referensi langsung ke transaksi bisnis atau operasional perusahaan (Order, Project, Request).

Plugin ini juga dirancang untuk partisipasi seluruh karyawan demi lingkungan kerja yang lebih aman melalui SEO (*Safety Environment Observation*) atau *Safety Card*.

---

## Daftar Isi

1. [Build & Instalasi](#1-build--instalasi)
2. [Opsi Database via SQL](#2-opsi-database-via-sql)
3. [Panduan Upgrade: Personnel Template](#3-panduan-upgrade-personnel-template)
4. [Konfigurasi Awal (Per Tenant)](#4-konfigurasi-awal-per-tenant)
5. [Penomoran Dokumen (Document Type)](#5-penomoran-dokumen-document-type)
6. [Arsitektur Workflow & Fitur Sistem](#6-arsitektur-workflow--fitur-sistem)
7. [Struktur Menu](#7-struktur-menu)
8. [Dokumentasi Fungsional](#8-dokumentasi-fungsional)
   - [Risk Setup](#risk-setup)
   - [Approval Matrix](#approval-matrix)
   - [HSE Incident & Recordable Case](#hse-incident--recordable-case)
   - [CAPA (Corrective and Preventive Action)](#capa-corrective-and-preventive-action)
9. [HSE Plugin — Sample Scenario](#9-hse-plugin--sample-scenario)
   - [Prasyarat (Master Setup)](#prasyarat-master-setup)
   - [Studi Kasus (Sample Scenario)](#studi-kasus-sample-scenario)
   - [Alur Proses Fungsional](#alur-proses-fungsional)
10. [Roadmap & Batasan Saat Ini](#10-roadmap--batasan-saat-ini)

---

## 1. Build & Instalasi

### Build dengan Maven (JDK 17)
```bash
cd workspace/idempiere && mvn install   # cukup sekali
cd ../org.nsoft.hse && mvn verify
```
Hasil build berupa file `target/org.nsoft.hse-13.0.0-SNAPSHOT.jar`, yang dapat di-install melalui OSGi Console atau Felix Web Console.

### Langkah Instalasi
1. **Import / Deploy Bundle:**
   - *Development (Eclipse):* `File > Import > Existing Projects`, pilih `org.nsoft.hse`, lalu tambahkan ke *launch configuration*.
   - *Server:* Export sebagai *Deployable plug-ins*, lalu install dan start di server iDempiere.
2. **Start Bundle:** Record *Report & Process* `HSE_Setup` beserta menunya akan terpasang otomatis melalui PackIn (`META-INF/2Pack_13.0.0.zip` dan `2Pack_13.0.1.zip`). Verifikasi statusnya di menu *Package Maintenance / Pack In*.
3. Login sebagai **System Administrator**, jalankan **Cache Reset**, *logout*, lalu login kembali.
4. Jalankan proses **`HSE_Setup`** (melalui menu atau tombol proses). Proses ini membangun tabel, *window*, menu, dan *sequence* (serupa PackIn standar iDempiere). Proses ini **idempoten** (aman diulang) dan wajib dijalankan ulang setiap kali ada tenant baru untuk kebutuhan penomoran dokumen.
5. Jalankan **Role Access Update**, *logout*, lalu login ke tenant operasional.

---

## 2. Opsi Database via SQL

Jika Anda ingin meninjau atau menerapkan DDL secara manual sebelum menjalankan `HSE_Setup`, tersedia beberapa skrip SQL di folder `sql/`:

| File Skrip | Kegunaan | Waktu Eksekusi |
| :--- | :--- | :--- |
| `HSE_database.sql` | Membuat tabel, *constraint*, dan *view* (tidak termasuk *window*, menu, atau *sequence*). | Sebelum `HSE_Setup` |
| `HSE_sample_config.sql` | Mengisi contoh konfigurasi awal. | Setelah `HSE_Setup` |
| `HSE_sample_data.sql` | Mengisi contoh data transaksi. | Setelah `HSE_Setup` |
| `HSE_Workflow_Standard.sql` | Membentuk *Workflow* standar iDempiere (`Start -> DocAuto -> DocPrepare -> DocComplete`) untuk menangani dokumen HSE. | Setelah `HSE_Setup` |

> **Catatan:**
> - `HSE_Setup` hanya akan menambahkan kolom yang belum ada jika `HSE_database.sql` sudah dijalankan.
> - Skrip SQL telah diuji pada **PostgreSQL 16** dengan tabel inti tiruan (belum diuji di database iDempiere produksi asli).
> - Sampel *Workflow* pada `HSE_Workflow_Standard.sql` mengacu pada `Process_add_asset`. Jika proses bawaan tersebut pernah dimodifikasi, akan muncul peringatan saat eksekusi, namun *workflow* tetap akan terbentuk.

---

## 3. Panduan Upgrade: Personnel Template

Pada versi terbaru, struktur **Personnel Template** diubah menjadi *header-detail*:

1. **Backup database** terlebih dahulu.
2. Install/update bundle terbaru, lakukan **Cache Reset**, lalu jalankan ulang **`HSE_Setup`** sebagai System Administrator.
3. Data lama akan dimigrasikan secara otomatis:
   - Satu *header* per user.
   - Setiap baris lama menjadi satu baris di `HSE_PersonnelDetail`.
   - *Header* ganda akan dinonaktifkan (tidak dihapus), dan kolom lama di database tetap dipertahankan.
4. Jalankan **Role Access Update**, *logout*, lalu login kembali.

**Dampak Fungsional:**
- Pada **Permit to Work** (tab *Personil*) dan **Permit Change**, sertifikat dipilih melalui field `HSE_PersonnelDetail_ID`. Wajib dipilih apabila personil memiliki lebih dari satu sertifikat aktif.
- Sertifikat yang *expired* sebelum permit selesai secara default hanya memunculkan peringatan di kolom **Certificate Warning**. Centang **Block If Expired** pada tab *Certificate* agar sistem menolak personil tersebut.

---

## 4. Konfigurasi Awal (Per Tenant)

Setelah login ke tenant baru:
1. Jalankan **Role Access Update**, *logout*, lalu login kembali.
2. Lengkapi master data:
   - **Risk Matrix Awal** (tinjau bersama tim HSE).
   - **Checklist Template**.
   - **Man Hours Standard**.
3. Konfigurasi **Approval Matrix**: hanya diperlukan untuk revalidasi permit (*Permit, Active*) dan pembatasan per *Permit Type* (baris dengan *PermitType: Permit*, status `SB` atau `RV`).
4. Aktifkan Scheduler: **Cek Permit Expired dan CAPA Overdue**.

---

## 5. Penomoran Dokumen (Document Type)

`HSE_Setup` secara otomatis membuat satu *Document Type* per tenant untuk setiap dokumen:

| Dokumen | DocBaseType | Prefix Awal |
| :--- | :---: | :---: |
| Work Reference | `HSW` | `WR` |
| HIRA | `HSH` | `HIRA` |
| JSA | `HSJ` | `JSA` |
| Permit to Work | `HSP` | `PTW` |
| Permit Change | `HSC` | `PTC` |
| Incident | `HSI` | `INC` |
| SEO | `HSS` | `SEO` |
| CAPA | `HSA` | `CAPA` |

- **Mengubah format nomor:** Login ke tenant → buka *window* **Document Type** → buka *sequence*-nya (`DocumentNo_HSE_...`), lalu sesuaikan *Prefix*, *Suffix*, *Decimal Pattern*, *Current Next*, atau *Restart sequence every Year*.  
  *Contoh prefix:* `PTW/@DateDoc<yyyy>@/@DateDoc<MM>@/`
- **Format khusus (misalnya Hot Work terpisah):** Buat *sequence* dan *Document Type* baru dengan `DocBaseType` yang sama, lalu centang **Document is Number Controlled**. User dapat memilihnya di field *Document Type* sebelum menyimpan.
- **Default:** Jika tidak dipilih, sistem memakai *Document Type* bertanda *Default* (termasuk untuk REST API, import, dan process).
- **Pasca upgrade:** Update bundle → jalankan ulang `HSE_Setup` (System) → jalankan *Role Access Update*. Role bertipe *Manual* perlu diberi *Document Action Access* secara terpisah.

---

## 6. Arsitektur Workflow & Fitur Sistem

- **Workflow Engine:** Seluruh dokumen transaksi menggunakan `DocAction` + `AD_Workflow` bawaan iDempiere. Kolom `HSEStatus` menunjukkan tahapan proses.
- **Relasi Work Reference:** Menggunakan *Foreign Key* bertipe (`Order`, `Project`, `Request`), bukan `Source_Table_ID` / `Record_ID`.
- **Audit & Lampiran:** Memanfaatkan fitur *Attachment* dan *Change Log* bawaan iDempiere (tidak membuat tabel `HSE_Attachment` atau `AuditTrail` terpisah).
- **Dashboard:** Berupa *SQL View* dan *window read-only* (KPI bulanan, CAPA *overdue*, *permit* aktif, dan masa berlaku sertifikat).

---

## 7. Struktur Menu

```text
HSE
├── Setup/Master
│   ├── Risk Matrix
│   ├── Approval Matrix
│   ├── Weather Location
│   ├── Checklist Template
│   ├── Equipment Template
│   ├── Equipment
│   ├── Man Hours Standard
│   ├── Man Hours
│   ├── *Generate Daily Man Hours(Proses bisa didaftarkan pada Scheduler belum terintegrasi dengan Data Absensi Karyawan)
│   └── *Initialize Risk Matrix
│   └── *Fetch data cuaca dari BMKG (Proses ini sebaiknya didaftarkan pada Scheduler)
├── Work Control          (Pengendalian Kerja)
│   ├── Work Reference
│   ├── HIRA
│   ├── JSA
│   ├── Permit to Work
│   ├── Permit Change
│   └── *Create Work Reference from Order
├── Events & Follow-up    (Kejadian & Tindak Lanjut)
│   ├── SEO
│   ├── Incident
│   ├── CAPA
│   └── *Check Expired Permits and Overdue CAPA
└── Report
    ├── HSE KPI
    ├── HSE CAPA Overdue
    ├── HSE Active Permit
    └── HSE Certificate Expiry
```

---

## 8. Dokumentasi Fungsional

### Risk Setup
Dikelola dalam satu *window* **HSE Risk Setup**:
- **Tab Risk Level:** Satu baris per level dengan rentang skor *Likelihood × Severity*, status *Acceptable*, dan tindakan wajib. Gunakan tombol **Generate Matrix** untuk mengisi atau memperbarui matriks.
- **Tab Risk Matrix:** Menampilkan sel milik level terpilih. Anda dapat mengganti *Risk Level* pada sel untuk memindahkannya (*catatan: perubahan manual akan tertimpa jika Generate Matrix dijalankan kembali*).

### Approval Matrix

Window **HSE Approval Matrix** memuat tab utama **Workflow Role** dan tab detail **Approval Matrix**.

**Tab Workflow Role** (hanya baca) menampilkan siapa yang berwenang menyetujui dokumen:

| Kolom | Isi |
| :--- | :--- |
| Name | Responsible: HSE Officer, HSE Manager, HSE Authorized Person, HSE QC Reviewer |
| Role | Role tenant yang dipetakan (kosong = belum diatur) |
| Authorized Users | User aktif yang memiliki role tersebut |

#### Peran pada Set Role Workflow

| Peran | Fungsi | Contoh jabatan |
| :--- | :--- | :--- |
| **HSE Officer** | Pemeriksa teknis pertama atas dokumen HSE | Safety Officer, HSE Staff |
| **HSE Manager** | Persetujuan tingkat manajemen untuk HIRA dan penutupan Incident | Manajer HSE |
| **HSE Authorized Person** | Pemberi izin kerja: persetujuan akhir Permit to Work dan Permit Change | Area Owner, Site Manager, Supervisor berwenang |
| **HSE QC Reviewer** | Pemeriksa mutu laporan SEO sebelum diteruskan ke PIC | QC / Koordinator SEO |

Kolom *Contoh jabatan* hanya saran; pemetaan role mengikuti struktur organisasi tenant.

| Dokumen | Tahap 1 | Tahap 2 |
| :--- | :--- | :--- |
| Work Reference | HSE Officer | – |
| HIRA | HSE Officer | HSE Manager |
| JSA | HSE Officer | – |
| Permit to Work | HSE Officer | HSE Authorized Person |
| Permit Change | HSE Officer | HSE Authorized Person |
| Incident (penutupan) | HSE Manager | – |
| CAPA (verifikasi) | HSE Officer | – |
| SEO | HSE QC Reviewer | PIC pada dokumen (dilewati untuk *Positive Observation*) |

Selain approval workflow, hanya **HSE Officer** yang dapat mereview Man Hours, termasuk mengubah atau menghapus data yang sudah direview.

**PIC** pada SEO bukan role yang dipetakan di sini. Approver-nya adalah user yang diisi pada dokumen.

**Pemisahan tugas** yang diperiksa sistem:
- Pembuat Work Reference, HIRA, JSA, atau Permit Change tidak boleh menyetujui dokumennya sendiri.
- Pembuat atau *Requester* Permit to Work tidak boleh menyetujui permit tersebut.
- Pelapor Incident tidak boleh menyetujui penutupannya.
- PIC CAPA tidak boleh memverifikasi tindakannya sendiri.

Sistem **tidak** mencegah satu user menyetujui dua tahap pada dokumen yang sama bila ia memiliki kedua role. Bila kedua tahap harus dilakukan orang berbeda, berikan kedua role kepada user yang berbeda.

#### Setup "Set Role Workflow"

Lakukan sekali per tenant setelah **HSE_Setup**, dan setiap kali pemetaan role berubah.

1. Siapkan role tenant (window **Role**), lalu berikan role itu kepada user yang berwenang (tab *User Assignment*).
2. Login di tenant (bukan System) dengan role yang punya akses ke proses *HSE - Set Role Workflow*.
3. Buka **HSE → Setup/Master → HSE Approval Matrix**.
4. Di tab **Workflow Role**, klik tombol **Set Role Workflow** di toolbar.
5. Pilih role untuk tiap responsible lalu klik OK. Parameter yang dikosongkan tidak mengubah pemetaan lama.
6. Hasil proses menampilkan role dan user tiap responsible yang diisi. Tekan *Refresh* bila grid belum berubah.

Pemetaan disimpan di `AD_WF_Responsible` sebagai *override* per tenant (`Override_ID` menunjuk responsible System), dibaca lewat view `HSE_WorkflowRole_V`. Dokumen tidak bisa diajukan bila role untuk tahapnya belum diatur.

**Tab Approval Matrix** (`HSE_ApprovalMatrix`) hanya dipakai untuk dua hal:

| Kegunaan | HSE Document | To Status | Permit Type |
| :--- | :--- | :--- | :--- |
| Membatasi approver per jenis permit (tahap HSE Review) | Permit | `SB` | wajib diisi |
| Membatasi approver per jenis permit (tahap Authorized Person) | Permit | `RV` | wajib diisi |
| Revalidasi permit (Suspended → Active) | Permit | `AC` | boleh kosong = semua jenis |

- Pembatasan per jenis permit adalah syarat **tambahan**: user tetap harus memiliki role workflow, dan sedang login dengan role yang tercantum di matriks.
- Revalidasi ditolak bila tidak ada baris yang cocok dengan role login.
- *Suspend*, penutupan Incident, HIRA, JSA, dan CAPA **tidak** diatur oleh matriks.

---

### HSE Incident & Recordable Case

Modul ini menangani pelaporan hingga investigasi kejadian. Proses dijalankan di *window* **HSE Incident** iDempiere (belum tersedia di FlowPiere). Pastikan role **HSE Manager** dan **HSE Officer** sudah dipetakan lewat window **HSE Approval Matrix** (lihat [Setup "Set Role Workflow"](#setup-set-role-workflow)).

#### Alur Status Incident
```text
Reported (RP) → Initial Assessment (AS) → Investigation (IN) → Action Open (AO) → Verification (VF) → Menunggu Approval → Closed
```

| Status | Tindakan & Syarat Wajib |
| :--- | :--- |
| **Reported (RP)** | Pastikan waktu kejadian, lokasi, dan uraian sudah terisi. Klik **Ubah Status → Initial Assessment**. |
| **Initial Assessment (AS)** | Isi **Classification** (wajib untuk lanjut). Tandai *Recordable* atau *Lost Time Injury* bila sesuai. Isi tindakan segera, catat korban/saksi di tab *Personel*. Pilih PTW yang disetujui → simpan → klik **Ambil Data PTW** (jika tanpa PTW, wajib isi *Alasan Tanpa PTW*). |
| **Investigation (IN)** | Tab *Investigasi*: isi kronologi, penyebab langsung, faktor kontribusi, dan **Root Cause** (wajib).<br>Tab *Review HIRA*: nilai semua baris. Hasil `"Tidak Efektif"` / `"Tidak Diterapkan"` wajib disertai bukti atau catatan. Jika ada bahaya baru, centang *Bahaya Tidak Ada di HIRA* dan isi uraiannya.<br>Tab *Alat dan Checklist PTW*: tandai alat terkait dan beri catatan. |
| **Action Open (AO)** | Klik **Buat CAPA** (bisa lebih dari satu). Minimal harus ada **1 CAPA** untuk lanjut ke *Verification*. |
| **Verification (VF)** | Semua CAPA terkait harus berstatus **Closed**. Jika ada bahaya terlewat atau kontrol tidak efektif, buat revisi HIRA dan pastikan berstatus **Approved**. Jika masih ada kekurangan, status dapat dikembalikan ke *Action Open*. |
| **Menunggu Approval** | Jalankan **Document Action → Complete**. Disetujui oleh **HSE Manager** (tidak boleh sama dengan pembuat laporan). |
| **Closed** | Incident resmi ditutup. Jika ditolak, status kembali ke *Verification*. |

#### Panduan Recordable Case & TRIR
**Recordable Case** adalah penanda klasifikasi statistik keselamatan (bukan cara membuat laporan). Plugin tidak memvalidasi kriterianya secara otomatis; penilaian mengacu pada prosedur HSE perusahaan / standar OSHA:
- Kematian, hari tidak masuk kerja (*lost time*), atau pembatasan/pindah tugas.
- Perawatan medis melebihi P3K.
- Pingsan, atau diagnosis serius dari tenaga medis.  
*(Near miss, luka P3K, atau kerusakan properti tanpa korban umumnya tidak dicentang.)*

**Efek di Sistem:**
- Mencentang **Lost Time Injury (LTI)** akan otomatis mencentang **Recordable Case** saat disimpan (menghapus centang LTI tidak otomatis menghapus *Recordable*).
- Seluruh Incident aktif (termasuk yang belum *Closed*) langsung dihitung pada dashboard menggunakan rumus:
  $$\text{TRIR} = \frac{\text{Jumlah Recordable} \times \text{HSE\_TRIR\_BASE}}{\text{Man Hours}}$$
  `HSE_TRIR_BASE` diatur di window **System Configurator**: `200000` (default, OSHA) atau `1000000` (IOGP/migas). Isi angka bulat tanpa titik/koma; nilai tidak valid dianggap `200000`. Bisa dibedakan per Tenant atau Organization.
  *(Jika data man hours periode tersebut belum tersedia, nilai TRIR akan kosong).*

---

### CAPA (Corrective and Preventive Action)

Modul untuk menindaklanjuti temuan hingga terbukti selesai. Setiap dokumen CAPA memiliki satu pemilik (**PIC**), tenggat waktu (**Due Date**), bukti penyelesaian, serta verifikasi independen.

#### Asal CAPA
- **Otomatis (dari SEO atau Incident):** Melalui tombol **Create CAPA**. Uraian dokumen sumber disalin ke kolom *Finding*. Khusus dari *Incident*, referensi *Permit* dan *HIRA* ikut tersalin.
- **Manual (dari HIRA, Permit, atau Audit):** Dibuat langsung di *window* **CAPA**.

#### Alur Status CAPA

| Status | Keterangan / Proses |
| :--- | :--- |
| **Open** | Dokumen CAPA baru dibuat. |
| **Assigned** | Diubah manual. **PIC** dan **Due Date** wajib diisi. |
| **In Progress** | Berubah otomatis saat *Action Plan* atau catatan bukti mulai diisi. |
| **Pending Verification** | PIC menjalankan **Complete**. Wajib melampirkan *Action Plan* serta lampiran/catatan bukti. |
| **Closed** | **HSE Officer** (bukan PIC) mengisi *Verification Result* dan *Effectiveness*, lalu klik **Approve**. |
| **Reopened** | Verifikasi ditolak, atau CAPA *Closed* dibuka kembali dengan alasan tertentu. |

> **Catatan:** Tab **Activities** berisi daftar langkah kerja. Langkah yang belum ditandai selesai tidak menghalangi pengajuan verifikasi.

#### Dampak ke Dokumen Lain
- **Incident:** Tidak dapat diajukan penutupan selama masih ada CAPA terkait yang belum **Closed**.
- **SEO:** Status tetap **Follow Up** selama masih terdapat CAPA terbuka.

#### Panduan Pengambilan Keputusan

| Pertanyaan Manajerial | Sumber Data | Tindak Lanjut |
| :--- | :--- | :--- |
| Apa yang terlambat, dan di siapa? | *Due Date*, *PIC* (`HSE_Overdue_V`) | Eskalasi atau redistribusi beban kerja. |
| Macet di tahap mana? | *Status* & *Status History* | Lama di *Assigned* = PIC belum mulai. Lama di *Pending Verification* = verifikasi tertahan. |
| Selesai tepat waktu? | *Date Approved* vs *Due Date* | Evaluasi kewajaran tenggat waktu dan kedisiplinan PIC. |
| Tindakannya berhasil? | *Effectiveness* | Hasil *Partial* / *Not Effective* membutuhkan kontrol lebih kuat. |
| Sering ditolak / dibuka lagi? | *Status History* (*Reopened*) | Perbaiki kualitas tindakan perbaikan dan kelengkapan bukti. |
| Kita reaktif atau proaktif? | *CAPA Source*, *Action Type* | Jika didominasi *Incident* & *Corrective*, perkuat SEO, inspeksi, dan tindakan preventif. |

> **Catatan KPI (`HSE_KPI_V`):** View ini menyajikan persentase penutupan CAPA per bulan pembuatan. Angka pada bulan terbaru wajar terlihat lebih rendah karena sebagian besar CAPA bulan tersebut belum mencapai jatuh tempo.

---

## 9. HSE Plugin — Sample Scenario

Bagian ini berisi panduan fungsional penggunaan **HSE Plugin** pada sistem iDempiere melalui simulasi skenario nyata (*end-to-end*) untuk pekerjaan berisiko tinggi (*Heavy Lift*).

### Prasyarat (Master Setup)

Sebelum menjalankan alur transaksi di bawah ini, pastikan seluruh konfigurasi awal berikut telah selesai dijalankan di sistem:
- **Risk Level** (Tingkat Risiko)
- **HIRA** (*Hazard Identification, Risk Assessment, and Determining Control*)
- **Integrasi Cuaca BMKG** (*Fetch Weather* otomatis)
- **Sertifikat Personnel & Equipment** (Seluruh data sertifikat personel dan alat angkat yang masih berlaku telah terdaftar)

---

### Studi Kasus (Sample Scenario)

**PT. ABC** (perusahaan bongkar muat) mendapatkan pesanan untuk pengangkatan **"Offshore Platform Module"**.

| Atribut | Detail |
| :--- | :--- |
| **Nomor Order** | `260221/SWO/ABC/12/2026` |
| **Tanggal Order** | 08/12/2026 |
| **Estimasi Waktu Kerja** | 10/12/2026 10:00 WIB s.d. 11/12/2026 18:00 WIB |
| **Lokasi Kegiatan** | Pelabuhan Jetty |

Atas pesanan ini, Departemen Operasional PT. ABC wajib menyiapkan seluruh dokumen **QHSE** sesuai Standar Operasional Prosedur (SOP) keselamatan kerja.

---

### Alur Proses Fungsional

#### 1. Pembuatan & Persetujuan *Work Reference*
**Tanggal:** 09/12/2026 | **Pelaksana:** Staff Operasional

Staff Operasional membuat dokumen *Work Reference* sebagai acuan pekerjaan berdasarkan nomor order `260221/SWO/ABC/12/2026`.
- **Nomor Dokumen:** `260125/WR/ABC/12/2026`
- **Alur Persetujuan (*Workflow Standard iDempiere*):**
  `Staff Operasional` → `Supervisor` → `Kepala Departemen`

#### 2. Pembuatan *Job Safety Analysis* (JSA)
**Tanggal:** 09/12/2026 | **Pelaksana:** Lifting Supervisor

Setelah *Work Reference* disetujui, *Lifting Supervisor* menyusun **JSA** karena pekerjaan ini jarang dilakukan dan masuk dalam kategori ***Heavy Lift***.

- **Nomor Dokumen:** `260010/JSA/ABC/12/2026`
- **Tanggal:** 09/12/2026
- **Nama Pekerjaan:** Pengangkatan Offshore Platform Module
- **Work Reference:** `260125/WR/ABC/12/2026`
- **Lokasi Kegiatan:** Pelabuhan Jetty
- **PPE/APD:** Sepatu Safety, Helm, Sarung Tangan, Kacamata Safety, Life Vest, *Full Body Harness*
- **Rencana Darurat:** APAR, P3K, *Ambulance* siaga di lokasi, dan *backup* komunikasi radio

##### Matriks Job Safety Analysis (JSA)

| No | Langkah Pekerjaan | Potensi Bahaya & Dampak | Pengendalian / Mitigasi |
| :- | :--- | :--- | :--- |
| 1 | **Persiapan area, cuaca & PTW** | Cuaca buruk, *swell*/ombak tinggi, miskomunikasi izin kerja → gagal angkat, benturan struktur. | Verifikasi *weather window* & batas *sea state*; *PTW* aktif; *SIMOPS check*; *TBT* menyamakan peran & komunikasi radio. |
| 2 | **Inspeksi *crane*, *rigging* & *padeye*** | *Sling* putus, *shackle* aus, *padeye* retak → *dropped object*, kerusakan modul/cedera fatal. | Cek sertifikasi & *color coding* alat angkat; *pre-use inspection*; pastikan *SWL* & *center of gravity* sesuai *lifting plan*. |
| 3 | **Pemasangan *sling* & *taglines*** | Terjepit *pinch point*, terjatuh ke laut/dek saat *hook-up* → luka berat/tenggelam. | Gunakan *push/pull pole* (hindari tangan di *pinch point*); pasang *tagline* panjang yang memadai; *barricade* area non-esensial. |
| 4 | ***Trial lift* & *lifting* utama** | *Swing* tak terkendali, *overload*, *snagging* kabel/pipa → *tipping*, tabrakan modul. | Lakukan *trial lift* beberapa cm untuk cek rem & keseimbangan; satu *banksman* aktif; dilarang melintas di bawah beban (*no-go zone*). |
| 5 | **Manuver & *landing* ke *grillages/seatings*** | *Misalignment*, *impact* keras, *stored energy* → kerusakan struktural, jari terjepit. | Gunakan *guide pins/stoppers*; *crew* menjaga jarak aman saat *touchdown*; *hold point* verifikasi elevasi & *leveling*. |
| 6 | **Pelepasan *rigging* & *demobilisasi*** | *Hook* mengayun, *sling* jatuh dari ketinggian → benturan/jatuh ke laut. | Lepas *shackle* setelah beban stabil penuh; turunkan *hook* terkendali; *housekeeping* & *handover* ke tim *hook-up/commissioning*. |

- **Alur Persetujuan JSA:**
  `Prepared by Lifting Supervisor` → `Technical Review (Role)` → `HSE Officer/Lead (Role)` → `Approved by Operational Manager (Role)`

#### 3. Pembuatan *Permit To Work* (PTW)
**Tanggal:** 09/12/2026 | **Pelaksana:** Lifting Supervisor (*Permit Applicant*)

*Lifting Supervisor* membuat dokumen PTW dengan nomor **`260115/PTW/ABC/12/2026`**.

##### Informasi Wajib pada PTW:
- **Referensi JSA:** Dipilih dari JSA yang telah disetujui; sistem akan secara otomatis menghasilkan (*generate*) tahapan/checklist pemeriksaan.
- **Lifting Plan:** Dilampirkan sebagai *attachment*.
- **Sertifikat Alat Angkat & Personnel Internal:** Dipilih dari master data HSE (*validasi sistem:* sertifikat yang sudah *expired* tidak dapat ditambahkan).
- **Laporan Cuaca:** Diambil secara otomatis (*generate*) dari data **BMKG** yang tersedia di dalam aplikasi.

##### Alur Persetujuan & Siklus Hidup PTW:
Alur PTW menggabungkan *workflow* standar iDempiere dan kontrol status khusus dari plugin HSE:

1. **Workflow Standar iDempiere:**
   `Prepared by Lifting Supervisor` → `Endorsement by HSE Officer` → `Approved by Operational Manager`

2. **Aksi Status Khusus (HSE Plugin):**

   | Status / Aksi | Fungsi |
   | :--- | :--- |
   | **Suspend** | Digunakan pejabat berwenang untuk menghentikan sementara *permit* yang sedang aktif (*approved*), misalnya karena insiden atau cuaca buruk. |
   | **Reactivate** | Mengaktifkan kembali PTW yang sempat di-*suspend* apabila kondisi/cuaca sudah kembali kondusif. |
   | **Expired** | Status otomatis ketika PTW telah melewati batas waktu akhir (*end time*). |
   | **Closure Review** | Digunakan untuk menutup *permit* dengan catatan khusus (misalnya pekerjaan selesai sebelum waktu *expired*). |

#### 4. Verifikasi Lapangan & Aktivasi PTW
**Tanggal:** 10/12/2026 | **Pelaksana:** HSE Officer & Operational Manager

- Pada hari pelaksanaan, *Lifting Supervisor* melakukan *submit* PTW (status menjadi **`In Progress`**).
- **HSE Officer** melakukan pengecekan fisik di lapangan menggunakan tablet/gadget dengan mengisi *checklist* data PTW (Alat Angkat, Personnel, *Checklist* JSA, dan Kondisi Cuaca).
- Jika seluruh data di lapangan telah sesuai, HSE Officer melakukan *approve* dokumen untuk diteruskan ke *Operational Manager*.
- Komunikasi radio dengan *Operational Manager* dilakukan untuk memastikan dokumen segera disetujui dan berstatus **`Active/Approved`** sebelum pekerjaan dimulai.

#### 5. Pelaporan *Safety Environment Observation* (SEO)
**Tanggal:** 10/12/2026 | **Pelaksana:** Karyawan / HSE Officer

- Saat kegiatan *lifting* berlangsung, karyawan yang melintas melihat potensi bahaya (contoh: salah satu kru tidak menggunakan APD).
- Temuan tersebut langsung dilaporkan melalui fitur **SEO (*Safety Environment Observation*)** sebagai bagian dari budaya keselamatan kerja.
- **HSE Officer** secara aktif memantau *dashboard* selama kegiatan berlangsung agar setiap laporan SEO dapat segera ditindaklanjuti.

#### 6. Penanganan Insiden (*Incident Management*)
**Tanggal:** 11/12/2026 | **Pelaksana:** HSE Officer / Operational Manager & Tim Investigasi (QHSE)

Pada hari kedua pelaksanaan terjadi sebuah insiden:
1. **Penghentian Pekerjaan:** HSE Officer atau *Operational Manager* segera melakukan **Suspend** pada PTW nomor `260115/PTW/ABC/12/2026`.
2. **Pembuatan Dokumen Insiden:** Tim investigasi (QHSE) membuat dokumen *Incident* dengan nomor **`260001/IN/ABC/12/2026`**.
3. **Otomasi Data:** Seluruh data terkait dari **PTW**, **HIRA**, dan **Laporan Cuaca** secara otomatis ditarik (*generate*) ke dalam dokumen Insiden ini.
4. **Investigasi & Review:** Tim memastikan seluruh dokumen pendukung sesuai prosedur, mengidentifikasi pihak/aset yang terlibat serta terdampak, lalu melakukan **review HIRA** apabila ditemukan potensi bahaya baru yang belum didefinisikan sebelumnya.

#### 7. Tindak Lanjut melalui CAPA
**Pelaksana:** Manajemen / QHSE

Berdasarkan laporan **Incident** dan/atau **SEO**, manajemen dapat meneruskan temuan tersebut ke dokumen **CAPA (*Corrective Action & Preventive Action*)** untuk menganalisis akar permasalahan (*root cause*) dan menetapkan tindakan perbaikan maupun pencegahan agar insiden serupa tidak terulang kembali.

---

## 10. Roadmap & Batasan Saat Ini

### Belum Dikerjakan
- PDF Berita Acara (JasperReports)
- PWA / Mobile App
- Notifikasi per *event*
- Pembuatan otomatis *Work Reference* saat PO disetujui
- Grafik visualisasi dashboard
- Penyamaran identitas pelapor SEO
- Pembatasan khusus data *Incident* (saat ini diatur lewat *Role*)
- Modul Phase 5 (Inspeksi, Training, APD, Audit, Legal)
- *Unit test*

### Batasan PackIn Workflow Manual (`packin/Workflow.zip`)
File `packin/Workflow.zip` berisi export *workflow* `Process_HSE_*` yang merujuk UUID tabel, kolom, dan *responsible* dari database sumber, sehingga hanya cocok untuk memulihkan database sumber (atau salinannya). Pada database baru, *workflow* dibuat melalui `HSE_Setup`.

Batasan export saat ini:
- *Search Key* node approval berakhiran `_old`, padahal `SeoActivityHandler` mencari `HSE_SEO_PIC`.
- Kondisi/cabang SEO untuk *Positive Observation* (lewati Approval PIC) belum tersedia.
