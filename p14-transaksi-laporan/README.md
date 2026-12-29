# P14 - Transaksi, Laporan, dan Uji Kegunaan (SiPerpus)

Fahrizal Pratama - 2410010545  
Kelas 5B

Lanjutan proyek `p12-dao-jdbc-siperpus` dan `p13-exception-junit`, sudah termasuk Tugas 1 (ekspor CSV) dan Tugas 2 (halaman laporan). Database yang dipakai `pbo2_perpustakaan` di MySQL bawaan XAMPP. Sebelum menjalankan aplikasi, salin `config.example.properties` menjadi `config.properties`.

## Hasil test

Run → Test Project di NetBeans: **39 test lulus**.

![Test Results 39 test lulus](screenshots/test-results-39-lulus.png)

## Jawaban eksperimen Praktikum 6

1. **`IS NULL` di `LaporanDaoJdbc.peminjamanAktif` diganti `= NULL`.**
   Tabel di halaman Peminjaman jadi kosong dan statusnya "0 buku belum dikembalikan", padahal ada 4 buku yang belum kembali. Tidak ada pesan kesalahan karena query-nya tetap sah. Di SQL, `NULL` berarti nilainya tidak diketahui, jadi perbandingan `= NULL` tidak pernah bernilai benar dan semua baris tersaring. Karena itu harus memakai `IS NULL`. Setelah dicoba, kodenya dikembalikan seperti semula.

2. **Meminjamkan buku kepada anggota yang sama sampai empat kali.**
   Siti Rahmah meminjam BD-001, GIT-001, dan JRK-001, dan ketiganya berhasil. Waktu meminjam buku keempat (RPL-001) muncul pesan "Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu." Pesan itu dihasilkan oleh `PeminjamanService` di method `pinjam`, yang melempar `AturanPeminjamanException` karena jumlah pinjaman aktif sudah mencapai `BATAS_PINJAM` (3). `PeminjamanController` hanya menangkap exception itu dan menampilkannya lewat `tampilkanPeringatan`.

3. **Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku.**
   Peminjaman PBO-001 oleh Nur Aisyah (jatuh tempo 12/09/2026) dikembalikan dengan tanggal 29/12/2026. Terlambat 108 hari, jadi dendanya Rp108.000. Di tab Buku, stok PBO-001 langsung berubah dari 2 menjadi 3. Ada dua sebabnya. Pertama, `PeminjamanService.kembalikan` menambah stok dan menyimpannya ke MySQL. Kedua, `JendelaUtama` menjalankan `halamanTabStateChanged` setiap kali tab dibuka, dan method itu memanggil `BukuController.segarkan()` yang membaca ulang data buku dari database.

## Jawaban eksperimen Tugas 2

1. **Laporan 01/09/2026 sampai 30/09/2026 dengan status Terlambat.**
   Pada 29/12/2026 muncul 4 transaksi: Nur Aisyah, Ahmad Fauzi, Rizky Pratama, dan Budi Santoso. Hasilnya bisa berbeda di hari lain karena status Terlambat tidak disimpan di database, tetapi dihitung saat laporan dibuka dengan membandingkan jatuh tempo dan tanggal hari ini (`LocalDate.now()`). Contohnya, peminjaman Budi Santoso jatuh tempo 02/10/2026. Kalau laporan dibuka tanggal 1 Oktober 2026, peminjaman itu belum termasuk Terlambat. Hasilnya juga berubah kalau bukunya sudah dikembalikan.

2. **Ekspor CSV lalu dibuka di Excel.**
   Kolom Denda bisa dijumlahkan. Rumus `=SUM(J2:J9)` menghasilkan 6000, sama dengan total denda Rp6.000 di aplikasi. Ini karena `EksporCsv` mengambil nilai dari TableModel yang berupa angka (`3000`), bukan teks `Rp3.000`. Tulisan rupiah hanya dibuat oleh `RupiahRenderer` untuk tampilan. Waktu dibuka lewat File → Open, Excel di laptop saya menampilkan Text Import Wizard, jadi pemisahnya dipilih Semicolon dulu supaya kolomnya terpisah.

3. **Cetak dengan Microsoft Print to PDF.**
   File PDF berisi judul "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026" di bagian atas dan "Halaman 1" di bagian bawah. Semua kolom muat dalam satu halaman karena memakai `JTable.PrintMode.FIT_WIDTH`. Judul berasal dari `LaporanController.cetak`, sedangkan nomor halaman dari `MessageFormat("Halaman {0}")` di `PanelLaporan`.

## Deklarasi penggunaan AI

Saya memakai Claude (Anthropic) untuk membaca Modul 14, membuat proyek `p14-transaksi-laporan`.
