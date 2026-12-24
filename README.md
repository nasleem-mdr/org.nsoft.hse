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

## Konfigurasi awal (per tenant)
1. Jalankan *Role Access Update*, logout, login.
2. *Isi Risk Matrix Awal* (tinjau bersama tim HSE), *Checklist Template*, *Man Hours*.
3. *Approval Matrix*: hanya untuk revalidasi permit (Permit, Active) dan pembatasan per Permit Type
   (baris dengan PermitType: Permit, status SB atau RV).
4. Scheduler: *Cek Permit Expired dan CAPA Overdue*.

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

