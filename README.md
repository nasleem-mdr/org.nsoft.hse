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
2. Login **System Administrator**. Buat satu record di *Report & Process*:
   - Search Key: `HSE_Setup`, Name: `HSE Setup`, Data Access Level: `System only`
   - Classname: `org.nsoft.hse.setup.HSESetup`
3. Jalankan `HSE_Setup` (lewat menu atau tombol jalankan pada process tersebut). Aman diulang;
   ulangi juga setiap ada tenant baru (untuk penomoran dokumen).
4. Jalankan *Role Access Update*, logout, login ke tenant.

## Opsi: buat database lewat SQL
`sql/HSE_database.sql` membuat tabel, constraint, dan view. Jalankan sebelum `HSE_Setup` jika ingin DDL
diterapkan manual/direview dulu (`HSE_Setup` hanya menambah kolom yang belum ada). Skrip ini tidak
membuat window, menu, atau sequence; bagian itu tetap dari `HSE_Setup`.
Skrip diuji di PostgreSQL 16 dengan tabel inti tiruan, belum di database iDempiere asli.

## Konfigurasi awal (per tenant)
1. Menu HSE > *Set Role Workflow*: pilih role untuk HSE Officer, HSE Manager, Authorized Person, QC Reviewer.
2. Jalankan *Role Access Update*, logout, login.
3. *Isi Risk Matrix Awal* (tinjau bersama tim HSE), *Checklist Template*, *Man Hours*.
4. *Approval Matrix*: hanya untuk revalidasi permit (Permit, Active) dan pembatasan per Permit Type
   (baris dengan PermitType: Permit, status SB atau RV).
5. Scheduler: *Cek Permit Expired dan CAPA Overdue*.

## Workflow (dibuat otomatis oleh HSE_Setup)
| Dokumen | Dikerjakan saat Draft | Document Action: Complete lalu approval |
|---|---|---|
| Work Reference | - | HSE Officer |
| HIRA | isi detail | HSE Officer > HSE Manager |
| Permit | isi permit | HSE Officer > Authorized Person |
| Incident | Ubah Status: AS, IN, AO, VF | HSE Manager (penutupan) |
| CAPA | Ubah Status: AS, IP | HSE Officer (verifikasi; bukan PIC) |
| SEO | isi temuan | QC Reviewer > PIC |

Permit setelah aktif: Ubah Status (Suspend, Aktifkan Kembali, Expired, Closure Review), lalu Document Action: Close.
Ditolak: perbaiki lalu Document Action: Prepare. CAPA Closed dapat di-Re-activate.
HIRA revisi yang disetujui membuat versi lama Obsolete. Permit hanya bisa diajukan bila Work Reference Approved.

Catatan: bila pengaju punya role approver, iDempiere mencoba auto-approve; tahap itu dilewati otomatis hanya
jika aturan pemisahan tugas terpenuhi (mis. QC pada SEO), selain itu tetap menunggu user lain.

Update dari versi sebelumnya: jalankan ulang `HSE_Setup`. Dokumen yang sedang menunggu approval harus diajukan ulang.

Uji per dokumen: alur normal, approve oleh user tanpa role, approve sendiri, reject lalu ajukan ulang.

## Perbedaan dari blueprint
- Semua dokumen transaksi memakai DocAction + AD_Workflow; `HSEStatus` menunjukkan tahap.
- Sumber Work Reference memakai FK bertipe (Order, Project, Request), bukan Source_Table_ID/Record_ID.
- Lampiran dan change log memakai fitur bawaan iDempiere; tidak ada tabel HSE_Attachment/AuditTrail.
- Dashboard berupa view + window read-only (KPI bulanan, CAPA overdue, permit aktif).

## Belum dikerjakan
PDF Berita Acara (JasperReports), PWA/mobile, notifikasi per event, pembuatan otomatis
Work Reference saat PO disetujui, grafik dashboard, penyamaran identitas pelapor SEO, pembatasan khusus
data incident (atur lewat role), modul Phase 5 (inspeksi, training, APD, audit, legal), unit test.
