# Aplikasi Inventaris Kantor Notaris (Java Swing + MySQL)

Aplikasi desktop berbasis Java Swing untuk mengelola data inventaris kantor notaris/PPAT. Aplikasi ini terhubung ke database MySQL (XAMPP) dan menyediakan form CRUD (Simpan, Ubah, Hapus, dan tampil data) untuk tujuh tabel.

Dibuat sebagai tugas praktikum Pemrograman Berorientasi Objek (PBO) dengan NetBeans.

## Identitas

| | |
|---|---|
| Nama | Maria Aulia |
| NPM | 2410010491 |
| Kelas | 5E |

## Fitur

- Halaman utama dengan tombol menuju tujuh form.
- Form CRUD untuk tabel **Lokasi, Divisi, Karyawan, Barang, Inventaris, Mutasi,** dan **User**.
- Data tampil di tabel. Klik satu baris untuk mengisi form.
- Mengetik kunci data (ID, kode barang, atau email) akan memuat datanya ke form.
- Pengecekan data ganda untuk **Barang** (kode barang) dan **User** (email).
- Pesan peringatan bila isian wajib kosong, isian angka tidak valid, atau data masih dipakai tabel lain.

## Teknologi

- Java (JDK 17 atau lebih baru)
- Java Swing (NetBeans GUI Builder)
- MySQL / MariaDB melalui XAMPP
- JDBC (MySQL Connector/J, sudah ada di folder `lib`)
- NetBeans IDE (Ant project)

## Struktur Project

```
hukum_2410010491/
├── build.xml
├── manifest.mf
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── nbproject/
└── src/
    ├── crud/
    │   └── crud.java            # koneksi database dan perintah SQL
    ├── frame/
    │   ├── frameUtama           # halaman utama
    │   ├── frameLokasi
    │   ├── frameDivisi
    │   ├── frameKaryawan
    │   ├── frameBarang
    │   ├── frameInventaris
    │   ├── frameMutasi
    │   └── frameUser            # masing-masing berisi .java dan .form
    └── praktekpbo/
        └── Praktekpbo.java      # kelas utama (main)
```

## Database

Nama database: **`hukum_2410010491`**

| Tabel | Kolom |
|---|---|
| `lokasi` | id, nama_lokasi |
| `divisi` | id, nama_divisi |
| `karyawan` | id, divisi_id, lokasi_id, nama_krywn, jabatan |
| `barang` | id, kode_barang, merek, status_barang, keterangan, tgl_masuk |
| `inventaris` | id, barang_id, karyawan_id, status_inventaris, waktu_penyerahan, keterangan, tanggal_keluar |
| `mutasi` | id, karyawan_1_id, karyawan_2_id, barang_id, tanggal_mutasi |
| `user` | id, email, password |

Relasi antar tabel (foreign key):

- `karyawan.divisi_id` ke `divisi.id`
- `karyawan.lokasi_id` ke `lokasi.id`
- `inventaris.barang_id` ke `barang.id`
- `inventaris.karyawan_id` ke `karyawan.id`
- `mutasi.barang_id` ke `barang.id`
- `mutasi.karyawan_1_id` dan `mutasi.karyawan_2_id` ke `karyawan.id`

File SQL database tidak disertakan di repositori ini. Buat database `hukum_2410010491` di phpMyAdmin, lalu impor file `.sql` miliknya.

## Cara Menjalankan

1. Nyalakan **MySQL** di XAMPP (Start).
2. Pastikan database `hukum_2410010491` sudah ada beserta tabelnya.
3. Buka project di NetBeans: **File, Open Project**, lalu pilih folder project ini.
4. Atur Java Platform bila diminta: klik kanan project, **Properties, Libraries, Java Platform**, lalu pilih JDK 17 atau lebih baru.
5. Klik kanan project, pilih **Clean and Build**, lalu **Run** (F6). Kelas utamanya `praktekpbo.Praktekpbo`.

### Pengaturan koneksi

Pengaturan koneksi ada di `src/crud/crud.java`:

```java
private String username ="root";
private String password ="";
private String urlDatabase ="jdbc:mysql://localhost:3306/hukum_2410010491";
```

Ubah nilainya bila user, password, atau port MySQL di komputermu berbeda.

## Cara Memakai

| Aksi | Cara |
|---|---|
| Menambah data | Isi form, lalu klik **Simpan** |
| Memilih data | Klik baris di tabel, atau ketik ID/kode/email lalu tekan satu tombol lagi |
| Mengubah data | Pilih data, ubah isian, lalu klik **Ubah** |
| Menghapus data | Pilih data, lalu klik **Hapus** |

Catatan:

- Kolom `id` pada tabel selain Barang dan User bersifat otomatis (auto increment), jadi tidak perlu diisi saat menyimpan data baru.
- Kolom yang berisi ID tabel lain (misalnya `divisi_id`, `barang_id`) harus diisi ID yang sudah ada di tabel asalnya.
- Format tanggal: `yyyy-MM-dd HH:mm:ss` (boleh hanya `yyyy-MM-dd`). Pada kolom yang punya waktu otomatis, kosongkan isian untuk memakai waktu sekarang.
- Data yang masih dipakai tabel lain (misalnya barang yang sudah ada di inventaris) tidak bisa dihapus.
