# org.nsoft.hse — HSE Plugin for iDempiere

Modul **Health, Safety, and Environment (HSE)** terintegrasi untuk **iDempiere ERP**. Plugin ini dirancang bukan sekadar sebagai digitalisasi formulir manual, melainkan sebagai sistem pengendalian risiko keselamatan kerja, pemantauan aktivitas operasional, pelaporan kejadian, dan pengambilan keputusan manajemen berbasis data HSE secara *real-time*.

Seluruh aktivitas HSE saling terhubung dan memiliki referensi langsung ke transaksi bisnis atau operasional perusahaan (Order, Project, Request).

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
9. [Roadmap & Batasan Saat Ini](#9-roadmap--batasan-saat-ini)

---

## 1. Build & Instalasi

### Build dengan Maven (JDK 17)
```bash
cd workspace/idempiere && mvn install   # cukup sekali
cd ../org.nsoft.hse && mvn verify
