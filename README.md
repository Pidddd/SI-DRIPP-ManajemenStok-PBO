# SI-DRIPP — Sistem Manajemen Inventaris & Mutasi Stok (Proyek Akhir PBO)

Aplikasi desktop berbasis **Java Swing (Apache NetBeans + Maven)** yang terhubung ke database **PostgreSQL** menggunakan **JDBC (`PreparedStatement`)** untuk pengelolaan mutasi stok (Stok Masuk dan Stock Opname) pada studi kasus **MKP Store Malang**.

---

## Anggota Kelompok & Pembagian Tugas
**Kelompok 4 (404: Error Found) — Kelas TI-2B**  
Program Studi D-IV Teknik Informatika, Politeknik Negeri Malang

| No | Nama Lengkap Mahasiswa | NIM | Peran & Fokus Pengerjaan |
| :-: | :--- | :--- | :--- |
| 1 | Ahmad Rafid Riqkullah | 254107020078 | **Project Manager & Database Developer** (`schema_sidripp_pbo.sql`, `DatabaseConnection.java`, `Main.java`) |
| 2 | Muhammad Toriq Januarsyah | 254107020075 | **Back-End Developer & QA** (`model/*` & `repository/*` — logika OOP, JDBC CRUD, & pengujian) |
| 3 | I Gusti Agung Timothy P.A.P. | 254107020157 | **Front-End Developer & Dokumentasi** (`FormManajemenStok.java` — tabel stok, riwayat mutasi, & laporan) |
| 4 | Inas Asami El Murtadho | 254107020165 | **Front-End Developer & UI/UX** (`FormLogin.java` & layout/styling komponen Swing) |

---

## 1. Struktur Folder & Package

```text
SI-DRIPP-ManajemenStok-PBO/
├── database/
│   └── schema_sidripp_pbo.sql
├── src/main/java/id/ac/polinema/sidripp/
│   ├── Main.java
│   ├── config/
│   │   └── DatabaseConnection.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Produk.java
│   │   ├── AktivitasStok.java
│   │   ├── StokMasuk.java
│   │   └── StockOpname.java
│   ├── repository/
│   │   ├── MutasiRepository.java
│   │   ├── MutasiRepositoryImpl.java
│   │   ├── ProdukRepository.java
│   │   └── UserRepository.java
│   └── ui/
│       ├── FormLogin.java
│       └── FormManajemenStok.java
├── pom.xml
├── .gitignore
└── README.md
```

---

## 2. Spesifikasi Teknis

### A. Teknologi & Lingkungan
- **Bahasa**: Java (Maven project, konfigurasi `pom.xml`)
- **GUI**: Java Swing (`javax.swing.JFrame`)
- **Database**: PostgreSQL (`org.postgresql:postgresql:42.7.4`)
- **IDE**: Apache NetBeans (Maven)

### B. Rancangan Database (`database/schema_sidripp_pbo.sql`)
1. **Tabel `users`**: menyimpan data akun pengguna (`id_user`, `username`, `password`, `nama_lengkap`, `role`, `created_at`).
2. **Tabel `produk`**: menyimpan master data barang (`id_produk`, `kode_produk`, `nama_produk`, `kategori`, `satuan`, `stok`, `harga`, `created_at`, `updated_at`).
3. **Tabel `mutasi_stok`**: mencatat riwayat perubahan stok (`id_mutasi`, `id_produk` FK, `id_user` FK, `jenis_aktivitas` [`STOK_MASUK` / `STOCK_OPNAME`], `jumlah`, `stok_sebelum`, `stok_sesudah`, `keterangan`, `tanggal_mutasi`).

### C. Spesifikasi Package & Penerapan Konsep PBO

| Package | Class / Interface | Peran & Konsep PBO |
| --- | --- | --- |
| `config` | `DatabaseConnection` | Koneksi JDBC tunggal (*Singleton*/helper) ke PostgreSQL (`sidripp_pbo`). |
| `model` | `User`, `Produk` | **Encapsulation**: atribut `private`, konstruktor, serta *getter/setter*. |
| `model` | `AktivitasStok` | **Abstraction**: kelas `abstract` induk mutasi stok (method abstrak perhitungan stok baru, jenis aktivitas, dan jumlah). |
| `model` | `StokMasuk`, `StockOpname` | **Inheritance & Polymorphism**: mewarisi `AktivitasStok` dan meng-*override* logika perhitungan stok (`stok + jumlahMasuk` vs penyesuaian `stokFisik` & selisih). |
| `repository` | `MutasiRepository` | **Interface**: kontrak operasi persistensi mutasi stok (`save`, `findAll`, `findByProdukId`). |
| `repository` | `MutasiRepositoryImpl` | Implementasi JDBC dari `MutasiRepository` (mencatat mutasi & memperbarui stok produk secara transaksional). |
| `repository` | `ProdukRepository` | Operasi CRUD master produk (`findAll`, `findById`, `save`, `update`, `updateStok`, `delete`). |
| `repository` | `UserRepository` | Autentikasi login & pencarian user (`authenticate`, `findByUsername`). |
| `ui` | `FormLogin` | GUI autentikasi pengguna sebelum masuk ke halaman utama. |
| `ui` | `FormManajemenStok` | GUI utama manajemen produk, input stok masuk, stock opname, dan tabel riwayat mutasi. |
| *(root)* | `Main` | Entry point aplikasi (`main`) untuk meluncurkan `FormLogin` pada *Event Dispatch Thread*. |

---

## 3. Pembagian Tugas Tim

> Silakan isi kolom **Penanggung Jawab** sesuai kesepakatan kelompok.

| Modul / Area | File Terkait | Deskripsi Tugas | Penanggung Jawab | Status |
| --- | --- | --- | --- | --- |
| **Database & Koneksi** | `schema_sidripp_pbo.sql`, `DatabaseConnection.java` | Merancang DDL/seed PostgreSQL dan konfigurasi koneksi JDBC. | *(Anggota 1)* | `[ ]` |
| **Model & Konsep PBO** | `User.java`, `Produk.java`, `AktivitasStok.java`, `StokMasuk.java`, `StockOpname.java` | Mengimplementasikan entitas, enkapsulasi, kelas abstrak, inheritance, dan polymorphism perhitungan stok. | *(Anggota 2)* | `[ ]` |
| **Repository (Data Access)** | `UserRepository.java`, `ProdukRepository.java`, `MutasiRepository.java`, `MutasiRepositoryImpl.java` | Mengimplementasikan query JDBC (CRUD produk, autentikasi user, transaksi mutasi stok). | *(Anggota 3)* | `[ ]` |
| **GUI & Integrasi** | `Main.java`, `FormLogin.java`, `FormManajemenStok.java` | Mendesain antarmuka Java Swing, validasi input, dan menghubungkan event UI ke layer repository. | *(Anggota 4)* | `[ ]` |

---

## 4. Alur Kerja Git & Cara Menjalankan

### Alur Kerja Tim (Disarankan)
1. Buat branch fitur dari `main`, misal: `git checkout -b feat/database`, `feat/model`, `feat/repository`, atau `feat/ui`.
2. Lakukan commit secara bertahap dengan pesan yang jelas.
3. Buat *Pull Request* ke branch `main` setelah lolos kompilasi di NetBeans.

### Menjalankan di NetBeans / Maven
1. Buka folder proyek di **Apache NetBeans** (**File → Open Project**).
2. Klik **Build (`F11`)** untuk memastikan seluruh dependensi Maven terunduh dan kode valid dikompilasi.
3. Klik **Run (`F6`)** untuk menjalankan `id.ac.polinema.sidripp.Main`.
