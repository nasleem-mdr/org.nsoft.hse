# org.nsoft.hse — HSE IDempiere Plugin 

## Description 
- Ini adalah plugin HSE(Health, Safety, and Environment).
- Aplikasi HSE ini dibangun sebagai sebuah modul terintegrasi di dalam iDempiere, bukan sekadar aplikasi untuk mengganti formulir manual menjadi formulir digital.
- Tujuan utamanya adalah membangun sistem pengendalian risiko keselamatan kerja, pemantauan aktivitas operasional, pelaporan kejadian, dan pengambilan keputusan manajemen berbasis data HSE secara real-time.
- Seluruh aktivitas HSE harus saling terhubung dan mempunyai referensi ke aktivitas bisnis atau operasional perusahaan.

## Build dengan Maven (JDK 17)
    cd workspace/idempiere && mvn install          # cukup sekali
    cd ../org.nsoft.hse && mvn verify
Hasil: `target/org.nsoft.hse-13.0.0-SNAPSHOT.jar`. Install lewat OSGi console / Felix Web Console.

## Instalasi
1. Eclipse: File > Import > Existing Projects, pilih `org.nsoft.hse`, tambahkan ke launch configuration
   (atau export sebagai "Deployable plug-ins" lalu install/start di server).
2. Start bundle. Record *Report & Process* `HSE_Setup` dan menunya terpasang otomatis lewat
   PackIn (`META-INF/2Pack_13.0.0.zip` dan `2Pack_13.0.1.zip`). Cek hasilnya di *Package Maintenance / Pack In*.
3. Login **System Administrator**, lakukan *Cache Reset*, logout, lalu login lagi.
4. Jalankan `HSE_Setup` (lewat menu atau tombol jalankan pada process tersebut). Aman diulang;
   ulangi juga setiap ada tenant baru (untuk penomoran dokumen).
5. HSE Setup sudah membangun table, windows, menu, ini sebenarnya mirip packin standar IDempiere.
6. Jalankan *Role Access Update*, logout, login ke tenant.

## Opsi: buat database lewat SQL
`sql/HSE_database.sql` membuat tabel, constraint, dan view. Jalankan sebelum `HSE_Setup` jika ingin DDL
diterapkan manual/direview dulu (`HSE_Setup` hanya menambah kolom yang belum ada). Skrip ini(HSE_database.sql) tidak
membuat window, menu, atau sequence; bagian itu tetap dari `HSE_Setup`.
Jika anda memerlukan sample transaksi, tersedia HSE_sample_config.sql dan HSE_sample_data.sql, dan jika anda memerlukan Workflow Standar IDempiere untuk handle Workflow HSE (Start->DocAuto->DocPrepare->Do complete) eksekusi juga HSE_Workflow_Standard.sql, silahkan eksekusi langsung di database setelah anda menjalankan HSE_Setup.
Skrip diuji di PostgreSQL 16 dengan tabel inti tiruan, belum di database iDempiere asli.

## Upgrade: Personnel Template menjadi header-detail
1. Backup database.
2. Install/update bundle, lakukan *Cache Reset*, lalu jalankan ulang `HSE_Setup` sebagai System Administrator.
3. Data lama dipindahkan otomatis: satu header per user, tiap baris lama menjadi satu baris di `HSE_PersonnelDetail`.
   Header ganda dinonaktifkan (bukan dihapus). Kolom lama di database tidak dihapus.
4. Jalankan *Role Access Update*, logout, login.

Di Permit (tab Personil) dan Permit Change, sertifikat dipilih lewat `HSE_PersonnelDetail_ID`.
Wajib dipilih bila personil punya lebih dari satu sertifikat aktif.

Sertifikat expired (tidak berlaku sampai permit selesai) hanya diberi peringatan di kolom *Certificate Warning*.
Centang *Block If Expired* pada tab *Certificate* agar personil dengan sertifikat tersebut ditolak.

## Konfigurasi awal (per tenant)
1. Jalankan *Role Access Update*, logout, login.
2. *Isi Risk Matrix Awal* (tinjau bersama tim HSE), *Checklist Template*, *Man Hours*.
3. *Approval Matrix*: hanya untuk revalidasi permit (Permit, Active) dan pembatasan per Permit Type
   (baris dengan PermitType: Permit, status SB atau RV).
4. Scheduler: *Cek Permit Expired dan CAPA Overdue*.

## Penomoran dokumen (Document Type)
`HSE_Setup` membuat satu Document Type per tenant untuk tiap dokumen:

| Dokumen | DocBaseType | Prefix awal |
|---|---|---|
| Work Reference | HSW | WR |
| HIRA | HSH | HIRA |
| Permit to Work | HSP | PTW |
| Permit Change | HSC | PTC |
| Incident | HSI | INC |
| SEO | HSS | SEO |
| CAPA | HSA | CAPA |

- Ubah format nomor: login ke tenant, window *Document Type*, buka sequence-nya (`DocumentNo_HSE_...`), lalu atur
  *Prefix*, *Suffix*, *Decimal Pattern*, *Current Next*, atau *Restart sequence every Year*. Contoh prefix:
  `PTW/@DateDoc<yyyy>@/@DateDoc<MM>@/`.
- Format lain (misalnya Hot Work terpisah): buat sequence dan Document Type baru dengan DocBaseType yang sama,
  centang *Document is Number Controlled*. User memilihnya di field *Document Type* sebelum menyimpan.
- Tanpa pilihan, dipakai Document Type *Default* (juga untuk REST, import, dan process).
- Setelah upgrade: update bundle, jalankan ulang `HSE_Setup` (System), lalu *Role Access Update*.
  Role *Manual* perlu diberi Document Action Access sendiri.

## Workflow (menggunakan Workflow engine IDempiere)
- Seperti sudah dijelaskan sebelumnya gunakan HSE_Workflow_Standard.sql untuk membentuk Workflow(AD_Workflow) sample Workflow diambil dari Process_add_asset, jika process ini sudah anda modifikasi akan ada peringatan pada saat anda eksekusi langsung di database.Worklow tetap terbentuk.
- Semua dokumen transaksi memakai DocAction + AD_Workflow; `HSEStatus` menunjukkan tahap.
- Sumber Work Reference memakai FK bertipe (Order, Project, Request), bukan Source_Table_ID/Record_ID.
- Lampiran dan change log memakai fitur bawaan iDempiere; tidak ada tabel HSE_Attachment/AuditTrail.
- Dashboard berupa view + window read-only (KPI bulanan, CAPA overdue, permit aktif).

## Belum dikerjakan
PDF Berita Acara (JasperReports), PWA/mobile, notifikasi per event, pembuatan otomatis
Work Reference saat PO disetujui, grafik dashboard, penyamaran identitas pelapor SEO, pembatasan khusus
data incident (atur lewat role), modul Phase 5 (inspeksi, training, APD, audit, legal), unit test.

## PackIn Workflow (manual, tidak otomatis)
`packin/Workflow.zip` berisi export workflow `Process_HSE_*`. File ini merujuk UUID tabel, kolom, dan
responsible dari database sumber, jadi hanya untuk memulihkan database tersebut (atau salinannya).
Di database baru, workflow dibuat oleh `HSE_Setup`.

Batasan export saat ini:
- Search Key node approval berakhiran `_old`, padahal `SeoActivityHandler` mencari `HSE_SEO_PIC`.
- Kondisi/cabang SEO untuk Positive Observation (lewati Approval PIC) tidak ada.

# DOKUMENTASI FUNGSIONAL
## MENU DAN FITUR
--HSE
----Setup/Master
------Risk Matrix
------Approval Matrix
------Checklist Template
------Equipment Template
------Equipment
------Man Hours Standard
------*Initialize Risk Matrix
------*Set Role Workflow
----Transaction
------Work Reference
------Hira
------Permit to Work
------Permit Change
------Incident
------SEO
------CAPA
----Report
------HSE KPI
------HSE CAPA Overdue
------HSE Active Permit
------HSE Certificate Expiry
### Risk Setup
Satu window *HSE Risk Setup*. Tab *Risk Level*: satu baris per level dengan rentang skor *Likelihood x Severity*,
*Acceptable*, dan tindakan wajib. Tombol *Generate Matrix* mengisi atau memperbarui matriks. Tab *Risk Matrix*
menampilkan sel milik level terpilih; ganti *Risk Level* pada sel untuk memindahkannya (tertimpa bila *Generate*
dijalankan lagi). Setelah upgrade: update bundle, jalankan `HSE_Setup`, lalu *Role Access Update*.

### Approval Matrix
Menu ini digunakan untuk mengatur konfigurasi Approval Matrix guna menentukan pihak atau role yang berwenang dalam menjalankan maupun menyetujui suatu proses tertentu, seperti menangguhkan (suspend) Permit to Work, menutup laporan insiden (Incident), serta tindakan operasional lainnya.

### HSE Incident
Ini adalah formulir untuk melakukan Investigasi terhadap Incident, setelah Insiden dilaporkan (Reported), 
Anda bisa merubah status (tekan tombol Ubah Status) dan pilih Initial Assessment. Urutan lengkapnya:

Reported → Initial Assessment → Investigation → Action Open → Verification → Menunggu Approval → Closed

- Reported (RP)
Pastikan waktu kejadian, lokasi, dan uraian sudah terisi. Lalu Ubah Status → Initial Assessment.
Initial Assessment (AS)
Isi Classification, yang wajib untuk lanjut. Tandai Recordable atau Lost Time Injury bila sesuai.
Isi tindakan segera, lalu catat korban dan saksi di tab Personel.
Pilih Permit to Work yang sudah disetujui, simpan, lalu tekan Ambil Data PTW. Kalau tidak ada PTW, isi Alasan Tanpa PTW.
Ubah Status → Investigation.
- Investigation (IN)
Tab Investigasi: isi kronologi, penyebab langsung, faktor kontribusi, dan Root Cause (wajib).
Tab Review HIRA: nilai semua baris. Hasil "Tidak Efektif" atau "Tidak Diterapkan" wajib diberi bukti atau catatan.
Kalau tidak ada bahaya di HIRA yang relevan, tandai Bahaya Tidak Ada di HIRA dan isi uraian bahaya baru.
Tab Alat dan Checklist PTW: tandai alat yang terlibat dan beri catatan.
Ubah Status → Action Open.

- Action Open (AO)
Tekan Buat CAPA, bisa lebih dari satu. Minimal harus ada satu CAPA untuk Ubah Status → Verification.
- Verification (VF)
Semua CAPA harus Closed. Alurnya: isi PIC dan Due Date → Assigned → isi rencana tindakan dan bukti → ajukan (Complete) → diverifikasi HSE Officer, yang bukan PIC.
Kalau ada bahaya terlewat atau kontrol "Tidak Efektif", buat revisi HIRA dan pastikan sudah Approved.
Bila masih ada yang kurang, status bisa dikembalikan ke Action Open.
- Ajukan penutupan
Jalankan Document Action → Complete. Status menjadi Menunggu Approval, lalu HSE Manager menyetujui, dan orang itu tidak boleh pembuat laporannya. Disetujui menjadi Closed, ditolak kembali ke - --Verification.
- Role HSE Manager dan HSE Officer harus sudah dipetakan lewat menu HSE - Set Role Workflow. Proses ini dijalankan di window HSE Incident iDempiere. FlowPiere belum punya halaman Incident.

# CAPA (Corrective and Preventive Action)

**CAPA (Corrective and Preventive Action)** adalah modul untuk menindaklanjuti temuan hingga terbukti selesai. Setiap dokumen CAPA memiliki satu pemilik (**PIC**), tenggat waktu (**Due Date**), bukti penyelesaian, serta proses verifikasi oleh pihak lain yang independen.

---

## Cara Kerja

### 1. Asal CAPA
* **Otomatis (dari SEO atau Incident):** Dibuat melalui tombol **Create CAPA**. Uraian dari dokumen sumber akan disalin ke kolom *Finding*. Khusus dari *Incident*, referensi *Permit* serta *HIRA* akan ikut tersalin.
* **Manual (dari HIRA, Permit, atau Audit):** Dibuat secara manual langsung di dalam *window* CAPA.

### 2. Alur Status

| Status | Keterangan / Proses yang Terjadi |
| :--- | :--- |
| **Open** | Dokumen CAPA baru dibuat. |
| **Assigned** | Diubah secara manual. **PIC** dan **Due Date** wajib diisi. |
| **In Progress** | Berubah otomatis saat *Action Plan* atau catatan bukti mulai diisi. |
| **Pending Verification** | PIC menjalankan aksi **Complete**. Wajib sudah memiliki *Action Plan* serta lampiran atau catatan bukti. |
| **Closed** | HSE Officer (bukan PIC) mengisi *Verification Result* dan *Effectiveness*, lalu melakukan **Approve**. |
| **Reopened** | Verifikasi ditolak, atau CAPA yang sudah *Closed* diaktifkan kembali dengan alasan tertentu. |

> **Catatan:** Tab **Activities** berisi daftar langkah kerja. Langkah yang belum ditandai selesai tidak menghalangi pengajuan verifikasi.

### 3. Pengaruh terhadap Dokumen Lain
* **Incident:** Tidak dapat diajukan untuk ditutup selama CAPA terkait belum berstatus **Closed**.
* **SEO:** Status akan tetap **Follow Up** selama masih terdapat CAPA yang terbuka.

---

## Informasi untuk Pengambilan Keputusan

Gunakan data dari modul CAPA untuk memantau performa dan mengambil keputusan manajerial berdasarkan panduan berikut:

| Pertanyaan | Sumber Data | Keputusan / Tindak Lanjut |
| :--- | :--- | :--- |
| **Apa yang terlambat, dan di siapa?** | *Due Date*, *PIC* (view `HSE_Overdue_V`) | Lakukan eskalasi atau distribusi ulang beban kerja. |
| **Macet di tahap mana?** | *Status* dan *Status History* | Lama di **Assigned** berarti PIC belum mulai. Lama di **Pending Verification** berarti proses verifikasi tertahan. |
| **Selesai tepat waktu?** | *Date Approved* dibanding *Due Date* | Evaluasi kewajaran tenggat waktu dan kedisiplinan PIC. |
| **Tindakannya berhasil?** | *Effectiveness* | Hasil *Partial* atau *Not Effective* memerlukan kontrol yang lebih kuat. |
| **Sering ditolak atau dibuka lagi?** | *Status History* (*Reopened*) | Perbaiki kualitas tindakan perbaikan dan kelengkapan bukti. |
| **Kita reaktif atau proaktif?** | *CAPA Source*, *Action Type* | Jika didominasi *Incident* dan *Corrective*, perkuat pelaksanaan SEO, inspeksi, dan tindakan preventif. |

### Catatan KPI (`HSE_KPI_V`)
View `HSE_KPI_V` menyajikan persentase penutupan CAPA per bulan pembuatan. Angka pada bulan terbaru wajar terlihat lebih rendah karena sebagian besar CAPA pada bulan tersebut belum mencapai jatuh tempo.
