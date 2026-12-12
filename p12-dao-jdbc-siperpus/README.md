# P12 - Integrasi GUI dan Database dengan DAO (SiPerpus)

Fahrizal Pratama - 2410010545  
Kelas 5B

Lanjutan proyek `p10-mvc-siperpus`. Data buku sekarang dibaca dan disimpan di MySQL (database `pbo2_perpustakaan` dari Pertemuan 11) lewat `BukuDaoJdbc`, bukan lagi di `List` memori. Server yang dipakai MySQL bawaan XAMPP (MariaDB), bukan Laragon, dengan alamat dan user yang sama (`localhost:3306`, `root`).

Kelas baru: `config/Database`, `dao/DataAksesException`, dan `dao/jdbc/BukuDaoJdbc`. `BukuController` sekarang membungkus setiap aksi dengan `jalankan()`, dan `AplikasiBuku` cuma berubah di baris pembuatan DAO dan judul jendela. `Buku`, `BukuDao`, `BukuTableModel`, serta `PanelBuku`, `DialogBuku`, dan `JendelaBuku` (beserta file `.form`) tidak berubah dari Pertemuan 10.

`config.properties` tidak ikut di-commit karena tercantum di `.gitignore`. Salin `config.example.properties` menjadi `config.properties` sebelum menjalankan aplikasi.

## Jawaban eksperimen Praktikum 6

1. **Tambah satu buku, tutup aplikasi, lalu jalankan lagi.**
   Saya menambah buku PBO-003 "Head First Java" (Kathy Sierra, 2022). Setelah aplikasi ditutup dan dijalankan ulang, buku itu masih ada dan tabel menampilkan 9 buku. Di Pertemuan 10 buku yang ditambahkan hilang setiap aplikasi ditutup, karena `BukuDaoMemori` hanya menyimpan data di `List` selama program berjalan. Sekarang `BukuDaoJdbc` menyimpannya ke tabel `buku` di MySQL, jadi datanya tetap ada walaupun aplikasi ditutup.

2. **Pilih PBO-001 lalu klik Hapus.**
   Setelah konfirmasi dijawab Yes, muncul pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." dengan detail `Cannot delete or update a parent row: a foreign key constraint fails ... CONSTRAINT fk_peminjaman_buku FOREIGN KEY (buku_id) REFERENCES buku (id)`. Penghapusan ditolak oleh MySQL karena PBO-001 masih dipakai di tabel `peminjaman`, dan constraint `fk_peminjaman_buku` melarang menghapus buku yang masih dirujuk. Kalimat pesannya berasal dari method `hapus` di `BukuDaoJdbc`, yang menangkap `SQLIntegrityConstraintViolationException` lalu melemparnya ulang sebagai `DataAksesException`. Bagian "Detail" ditambahkan oleh `jalankan()` di `BukuController` dari pesan exception aslinya, lalu ditampilkan view lewat `tampilkanKesalahan`.

3. **MySQL dihentikan, lalu klik Cari.**
   MySQL saya hentikan lewat tombol Stop di XAMPP (pengganti Laragon). Muncul pesan "Data buku gagal dibaca." dengan detail `Communications link failure` dan keterangan bahwa driver belum menerima paket apa pun dari server. Aplikasi tidak tertutup dan tabel masih menampilkan data terakhir yang sempat dimuat. Ini terjadi karena `SQLException` dari method `query` di `BukuDaoJdbc` dibungkus menjadi `DataAksesException`, lalu ditangkap `jalankan()` di controller dan diubah menjadi pesan untuk pengguna. MySQL dijalankan lagi setelahnya.

4. **UPDATE judul GIT-001 dari luar aplikasi, lalu klik Cari.**
   Query `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'` saya jalankan lewat tab SQL di phpMyAdmin (pengganti HeidiSQL). Setelah klik Cari, judul GIT-001 di tabel aplikasi langsung berubah menjadi "Pro Git Edisi 2". Sebabnya, aplikasi tidak menyimpan salinan data sendiri. Setiap klik Cari, controller memanggil `muatData()`, lalu `BukuDaoJdbc` menjalankan SELECT baru ke MySQL, jadi yang tampil selalu isi database terbaru, termasuk perubahan dari program lain.

5. **`new BukuDaoJdbc()` diganti `BukuDaoMemori.denganContoh()`, lalu MySQL dimatikan.**
   Aplikasi tetap berjalan normal walaupun MySQL mati. Tabel menampilkan 5 buku contoh dari `BukuDaoMemori`, dan klik Cari tidak memunculkan pesan kesalahan. `BukuDaoMemori` sama sekali tidak memakai database, dan controller serta view tidak perlu diubah karena keduanya hanya mengenal interface `BukuDao`. Selain mengganti baris itu, import `dao.jdbc.BukuDaoJdbc` juga perlu diganti `dao.memori.BukuDaoMemori` supaya bisa dikompilasi. Judul jendela masih bertuliskan "(MySQL)" karena teks itu ditulis manual di `AplikasiBuku`, bukan dari DAO yang dipakai.

Semua perubahan eksperimen dikembalikan seperti semula setelah diamati: kode kembali memakai `BukuDaoJdbc`, buku PBO-003 dihapus, dan judul GIT-001 dikembalikan menjadi "Pro Git".

## Deklarasi penggunaan AI

Saya memakai Claude (Anthropic) untuk membaca Modul 12, menyalin proyek `p10-mvc-siperpus` menjadi `p12-dao-jdbc-siperpus`, dan menuliskan kode `Database`, `DataAksesException`, `BukuDaoJdbc`, serta perubahan `BukuController` dan `AplikasiBuku` sesuai modul. Claude juga menjalankan aplikasi dan kelima eksperimen Praktikum 6 di laptop saya (XAMPP, NetBeans, dan phpMyAdmin), lalu membantu menyusun jawaban eksperimen berdasarkan hasil yang tampil saat aplikasi dijalankan. Saya memeriksa kode dan jawaban tersebut, memahami seluruh isinya, dan siap menjelaskannya.
