# org.nsoft.hse — HSE Terintegrasi (iDempiere 13, PostgreSQL)

## Status verifikasi
- Kode di-type-check terhadap source iDempiere `release-13` (0 error di kode plugin).
- SQL view KPI diuji di PostgreSQL 16 dengan tabel tiruan.
- BELUM dijalankan di server iDempiere. Uji di database non-produksi dan backup dulu.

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
1. Menu HSE > *Isi Risk Matrix Awal*, lalu tinjau hasilnya bersama tim HSE (angkanya hanya contoh).
2. *HSE Approval Matrix*: WAJIB minimal untuk HIRA=Approved, Permit=Active, Incident=Closed, CAPA=Closed.
   Tanpa baris ini transisi tersebut ditolak. Batasi akses window ini ke admin HSE.
3. *HSE Checklist Template*: isi per Permit Type (permit tanpa checklist tidak bisa di-review).
4. *HSE Man Hours*: jam kerja per bulan (dasar TRIR/LTIFR).
5. Scheduler: process `HSE - Cek Permit Expired dan CAPA Overdue` (per tenant, mis. tiap jam).

## Skenario uji awal
PO Complete > *Buat Work Reference dari Order* > HIRA + detail > In Review > Approve (user lain) >
Permit > Submitted > centang checklist > HSE Reviewed > Active (bukan pengaju) > Closure Review > Closed.
Uji juga penolakan: approve sendiri, checklist kurang, edit HIRA yang Approved, permit lewat waktu.
Ubah status lewat tombol **Ubah Status**.

## Workflow SEO (AD_Workflow `Process_HSE_SEO`)
Reporter (Document Action: Complete) > Review QC > Approval PIC > Complete.
Positive Observation melewati PIC. Dibuat oleh `HSE_Setup`; jalankan ulang setelah update plugin.

Per tenant:
1. Menu HSE > *Set Role QC Reviewer SEO*, pilih role QC (mis. Quality Control).
2. Jalankan *Role Access Update*.

Tahap: Draft > Menunggu Review QC > Menunggu PIC > Tindak Lanjut (ada CAPA terbuka) atau Closed.
Ditolak QC/PIC: status Not Approved, Reporter memperbaiki lalu Document Action: Prepare.
QC boleh mengganti PIC (simpan dulu, baru approve). Jangan memakai *Forward* pada approval PIC.
Bila pengaju sendiri punya role QC, tahap QC otomatis disetujui (perilaku standar iDempiere).

Uji: (1) alur normal, (2) user selain PIC mencoba approve, (3) reject oleh QC dan oleh PIC lalu ajukan ulang,
(4) Positive Observation, (5) SEO dengan CAPA terbuka lalu Close.

## Perbedaan dari blueprint
- SEO memakai DocAction + AD_Workflow. Dokumen lain: siklus status memakai kolom `HSEStatus` dengan aturan di model (berlaku untuk UI, REST, import),
  bukan DocAction, karena status seperti Suspended/Expired tidak ada padanannya.
- Sumber Work Reference memakai FK bertipe (Order, Project, Request), bukan Source_Table_ID/Record_ID.
- Lampiran dan change log memakai fitur bawaan iDempiere; tidak ada tabel HSE_Attachment/AuditTrail.
- Dashboard berupa view + window read-only (KPI bulanan, CAPA overdue, permit aktif).

## Belum dikerjakan
PDF Berita Acara (JasperReports), PWA/mobile, AD_Workflow untuk dokumen selain SEO, notifikasi per event, pembuatan otomatis
Work Reference saat PO disetujui, grafik dashboard, penyamaran identitas pelapor SEO, pembatasan khusus
data incident (atur lewat role), modul Phase 5 (inspeksi, training, APD, audit, legal), unit test.
