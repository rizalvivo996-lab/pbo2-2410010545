# P10 - Class Diagram dan MVC (SiPerpus)

Fahrizal Pratama - 2410010545  
Kelas 5B

Aplikasi data buku SiPerpus yang dipisah dengan pola MVC: model (`Buku`), DAO (`BukuDao`, `BukuDaoMemori`), view (`PanelBuku`, `DialogBuku`, `JendelaBuku` sebagai Form NetBeans dengan file `.form`, plus `BukuTableModel`), dan controller (`BukuController`). Titik awal aplikasi ada di `AplikasiBuku`.

## Jawaban eksperimen Praktikum 6

1. **`denganContoh()` diganti `new BukuDaoMemori()`.**
   Aplikasi tetap terbuka normal, tetapi tabel kosong (0 baris) karena DAO baru tidak berisi buku contoh. Tombol Tambah tetap bisa dipakai untuk mengisi data. Yang diubah hanya satu baris di `AplikasiBuku`. `BukuController`, `PanelBuku`, dan kelas view lain tidak perlu diubah karena hanya mengenal interface `BukuDao`, bukan cara data itu dibuat atau disimpan.

2. **Menambahkan buku berkode PBO-001.**
   Karena kode PBO-001 sudah dipakai buku contoh ("Core Java Fundamentals"), `BukuController` menemukan kode itu lewat `dao.cariKode(...)` dan menampilkan pesan kesalahan berjudul "Tidak Dapat Diproses" yang diawali "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog Tambah Buku terbuka lagi dan masih berisi isian yang tadi diketik (kode, judul, penulis, tahun, dan stok), jadi pengguna cukup mengganti kodenya tanpa mengetik ulang semuanya.

3. **`dao.hapus` dipindah ke `PanelBuku`.**
   `PanelBuku` harus mengimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` dan menyimpan objek DAO di dalamnya. Ini melanggar MVC karena view jadi tahu cara data disimpan dan ikut menjalankan logika aplikasi. Seharusnya view hanya menampilkan data dan meneruskan aksi pengguna, sedangkan keputusan menghapus (konfirmasi, memanggil DAO, memuat ulang tabel) dilakukan `BukuController`. Kalau dibiarkan, saat DAO diganti ke database, view juga ikut terdampak.

4. **Menambah `List<Buku> stokHabis();` di `BukuDao`.**
   Yang langsung gagal dikompilasi adalah `BukuDaoMemori`, dengan pesan: `BukuDaoMemori is not abstract and does not override abstract method stokHabis() in BukuDao`. Sebabnya, kelas yang meng-`implements` sebuah interface wajib menyediakan semua method interface tersebut. `BukuController` dan kelas view tidak error karena belum memanggil `stokHabis()`.

5. **Tombol Cetak tanpa event di `PanelBuku`.**
   Supaya tombolnya berfungsi, yang diubah adalah `BukuController`: memasang listener di tombol itu lalu menjalankan proses cetak di sana. `PanelBuku` cukup menyediakan getter tombolnya (misalnya `getCetakButton()`), sama seperti tombol Tambah, Ubah, Hapus, dan Cari. Aksinya tidak ditaruh di `PanelBuku` karena view tidak boleh berisi logika aplikasi atau mengakses data. Pekerjaan itu tugas controller.

Semua perubahan eksperimen dikembalikan ke kode semula setelah diamati.

## Deklarasi penggunaan AI

Saya memakai Claude (Anthropic) untuk membaca ulang Modul 10, menyalin kode non-GUI dari modul ke proyek, dan memandu langkah GUI Builder untuk `PanelBuku`, yang Design-nya saya susun sendiri di NetBeans. `DialogBuku` dan `JendelaBuku` (file `.java` dan `.form`) dibuatkan oleh Claude sesuai kode modul, lalu saya buka dan jalankan di NetBeans. Jawaban eksperimen Praktikum 6 disusun bersama Claude berdasarkan kode proyek, lalu saya cocokkan dengan hasil menjalankan aplikasi. Saya memahami seluruh kode yang saya kumpulkan dan siap menjelaskannya.
