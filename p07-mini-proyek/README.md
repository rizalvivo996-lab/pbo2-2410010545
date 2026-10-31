# Mini Proyek - Katalog Buku Perpustakaan

Fahrizal Pratama - 2410010545  
Kelas 5B

## Video demo

(https://drive.google.com/file/d/1BRmM6-x293771hWA4_dJf3DbEXOUhMV6/view?usp=sharing)

## Peta event

| Komponen | Event | Aksi |
|---|---|---|
| tambahButton, tambahItem (Ctrl+N) | actionPerformed | Membuka DialogBuku modal untuk menambah buku |
| ubahButton, ubahItem (Ctrl+E) | actionPerformed | Mengubah buku terpilih setelah nomor baris dikonversi ke model |
| hapusButton, hapusItem (Ctrl+D) | actionPerformed | Meminta konfirmasi sebelum menghapus buku terpilih |
| cariField | keyReleased | Menyaring kode, judul, atau penulis tanpa membedakan huruf besar/kecil |
| bukuTable | mouseClicked | Klik dua kali membuka dialog ubah buku |
| Pemilihan baris bukuTable | ListSelectionListener | Mengaktifkan Ubah/Hapus hanya saat ada pilihan |
| Header kolom bukuTable | TableRowSorter | Mengurutkan tabel, termasuk tahun secara numerik |
| Perubahan model/filter | TableModelListener / RowSorterListener | Memperbarui jumlah buku dan keadaan tombol |
| simpanButton pada DialogBuku | actionPerformed | Memeriksa kode, judul, dan tahun, lalu mengembalikan data buku |
| batalButton pada DialogBuku | actionPerformed | Menutup dialog tanpa menyimpan |
| keluarItem | actionPerformed | Menutup jendela |
| tentangItem | actionPerformed | Menampilkan informasi aplikasi dan identitas |

## Fitur

- Tabel kode, judul, penulis, tahun terbit, dan status menggunakan BukuTableModel yang menyimpan List object Buku.
- Lima buku contoh dimuat saat aplikasi dibuka.
- Tambah/ubah melalui DialogBuku modal; kode dan judul wajib diisi. Tahun harus angka dari 1900 sampai tahun berjalan. Kode duplikat ditolak.
- Hapus meminta konfirmasi; ubah/hapus tetap menggunakan baris model yang benar setelah sort/filter.
- Menu File, Buku, Bantuan; mnemonic Alt+F, Alt+B, Alt+A dan accelerator Ctrl+N/E/D.
- Label menampilkan jumlah buku yang terlihat, jumlah seluruh buku, dan jumlah buku tersedia pada seluruh katalog.
- JFrame dan JDialog masing-masing dilengkapi file .form. Tampilan menggunakan FlatLaf.

Data disimpan selama aplikasi berjalan. Menutup lalu membuka aplikasi akan memuat kembali lima data contoh; penyimpanan database/file belum menjadi kebutuhan modul P07.

## Deklarasi penggunaan AI

Saya menggunakan ChatGPT untuk membantu memahami modul, menyusun kelas data dan TableModel, menyiapkan Java Swing beserta metadata .form, mengembangkan event dan validasi, memeriksa kode, serta menyusun dokumentasi dan panduan demo. Pemeriksaan otomatis mencakup data, filter/sort, validasi dan komponen Swing; pengujian tab Design dan interaksi NetBeans serta video demo dilakukan pada laptop saya. Video demo belum dibuat oleh AI.
