# P11 - Akses Database dengan JDBC

Fahrizal Pratama - 2410010545  
Kelas 5B

Proyek ini menghubungkan Java ke database MySQL `pbo2_perpustakaan` memakai JDBC (MySQL Connector/J 8.4.0). Server database yang dipakai adalah MySQL bawaan XAMPP (MariaDB 10.4.32), bukan Laragon, dengan alamat, port, dan user yang sama (`localhost:3306`, `root`). Database dibuat dari skrip `database/pbo2_perpustakaan.sql` lewat menu Import di phpMyAdmin.

Semua query memakai `PreparedStatement` dan `try-with-resources`. Alamat, user, dan kata sandi database dibaca dari `config.properties`, yang tidak ikut di-commit karena tercantum di `.gitignore`. Contoh isinya ada di `config.example.properties`.

Kelas yang ada: `KoneksiDatabase`, `UjiKoneksi`, `CrudBukuKonsol`, `DemoSqlInjection`, dan `CrudAnggotaKonsol` (latihan mandiri).

## Tangkapan layar keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](screenshot/crud-anggota.png)

`CrudAnggotaKonsol` menambah anggota uji NPM 2410099999, mencarinya dengan kata "uji", mengubah emailnya (1 baris terpengaruh), lalu menghapusnya lagi, sehingga daftar anggota kembali seperti semula.

Percobaan menghapus anggota 2410010001 ditolak MySQL dengan pesan `Cannot delete or update a parent row: a foreign key constraint fails`. Anggota ini masih tercatat di tabel `peminjaman` (kolom `anggota_id` menunjuk ke id-nya), dan constraint `fk_peminjaman_anggota` melarang menghapus baris anggota yang masih dirujuk tabel lain. Kalau dibiarkan terhapus, data peminjamannya jadi menunjuk ke anggota yang sudah tidak ada.

## Jawaban eksperimen Praktikum 6

1. **MySQL dihentikan, lalu UjiKoneksi dijalankan.**
   Program tidak error besar, tetapi mencetak `Koneksi gagal: Communications link failure` diikuti keterangan bahwa driver belum menerima paket apa pun dari server. Connector/J tidak bisa tersambung ke `localhost:3306` karena server MySQL mati, lalu `SQLException` itu ditangkap blok `catch` di `UjiKoneksi`.

2. **config.properties diganti nama menjadi config.txt.**
   Program langsung berhenti dengan `Exception in thread "main" java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.` Exception dilempar dari method `bacaKonfigurasi` di `KoneksiDatabase` (baris 35), yang dipanggil oleh `buka()` lalu `UjiKoneksi.main`. Karena ini `IllegalStateException`, bukan `SQLException`, blok `catch` di `UjiKoneksi` tidak menangkapnya, jadi yang muncul stack trace, bukan pesan "Koneksi gagal". (Saat mencoba, program dijalankan dari folder yang tidak berisi `config.properties`, sehingga hasilnya sama dengan file yang sudah diganti nama.)

3. **Kode PBO-101 diubah menjadi PBO-001 di CrudBukuKonsol.**
   Daftar buku tampil dulu, lalu INSERT gagal dengan `java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'kode'` dari method `tambah`. Kode PBO-001 sudah dipakai buku "Core Java Fundamentals", dan kolom `kode` di tabel `buku` diberi constraint `UNIQUE`, jadi MySQL menolak kode yang sama dipakai dua kali. Program langsung berhenti, sehingga ubah stok, cari, dan hapus tidak dijalankan.

4. **Baris `ps.setString(1, "%" + kata + "%")` dihapus di cariJudul.**
   Tambah buku dan ubah stok tetap berhasil, tetapi saat `cariJudul` dijalankan muncul `java.sql.SQLException: No value specified for parameter 1` di `executeQuery()`. Query punya satu tanda tanya (`judul LIKE ?`), dan tanda tanya itu wajib diberi nilai sebelum query dijalankan. Karena program berhenti di situ, `hapus(id)` tidak sempat dijalankan dan buku PBO-101 tertinggal di database, jadi database perlu di-import ulang dari skrip.

Semua perubahan eksperimen dikembalikan ke kode semula setelah diamati.

## Deklarasi penggunaan AI

Saya memakai bantuan Claude untuk memahami dan mengerjakan tugas ini
