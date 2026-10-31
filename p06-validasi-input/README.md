# Tugas 6 — Validasi Input dan Kegunaan

Fahrizal Pratama — 2410010545  
Kelas 5B

## 1. Lembar peer review

Peninjau: **Randy Firmansyah**, dibantu ChatGPT dalam penyusunan penilaian. Menurut keterangan Fahrizal, Randy telah menyetujui isi penilaian pada 31 Oktober 2026. Aspek BV belum diverifikasi secara khusus.

[Lembar peer review (PDF)](docs/LEMBAR_PEER_REVIEW_RANDY.pdf)

![Lembar peer review digital](docs/peer-review-digital.png)

| No. | Heuristik | Temuan | Usulan skor | Saran |
|---|---|---|---|---|
| 1 | Visibilitas status sistem | Ringkasan "3 isian perlu diperbaiki" terlihat. | 0 | Pertahankan ringkasan status. |
| 2 | Kesesuaian dengan dunia nyata | Istilah NPM, program studi, dan jenis anggota mudah dipahami. | 0 | Pertahankan istilah yang digunakan. |
| 3 | Kendali dan kebebasan pengguna | Tombol Batal tersedia; perilaku konfirmasi belum diuji dalam pemeriksaan ini. | BV | Coba Batal lalu No; pastikan data tetap ada. |
| 4 | Konsistensi dan standar | Label, isian, serta pesan kesalahan menggunakan pola konsisten. | 0 | Pertahankan konsistensi. |
| 5 | Pencegahan kesalahan | Validasi menandai data salah. Filter ketikan dan persetujuan belum diuji langsung. | BV | Coba huruf pada NPM/HP serta tombol Daftar tanpa persetujuan. |
| 6 | Mengenali, bukan mengingat | Label dan pilihan prodi/jenis anggota tersedia pada form. | 0 | Pertahankan label yang jelas. |
| 7 | Fleksibilitas dan efisiensi | Pintasan keyboard dan urutan Tab belum diuji langsung. | BV | Coba Alt+N dan navigasi Tab. |
| 8 | Desain estetis dan minimalis | Ukuran form lebih besar dari versi sebelumnya dan ruang kosong masih cukup lebar. | 1 | Ringkaskan ukuran/jarak tanpa memotong pesan dan alamat. |
| 9 | Membantu memperbaiki kesalahan | Pesan NPM, email, dan HP terbaca lengkap serta menjelaskan aturan. | 0 | Pertahankan pesan yang spesifik. |
| 10 | Bantuan dan dokumentasi | Contoh email terlihat pada pesan; tooltip NPM belum diperiksa langsung. | BV | Arahkan mouse ke NPM untuk memeriksa petunjuk. |

0 = bukan masalah; 1 = kosmetik; BV = belum diverifikasi langsung. Penilaian disusun dengan bantuan AI dan disetujui Randy menurut keterangan Fahrizal.

## 2. Tabel temuan, perbaikan, dan commit

| Sumber/temuan | Perbaikan atau tindak lanjut | Commit perbaikan |
|---|---|---|
| saya(Fahrizal) dan randy mengerjakan bersama dan menilai 1 sama lain menggunakan bantuan AI: ukuran form besar/ruang kosong lebar (skor 1) | Saran merapikan ukuran/jarak belum diterapkan setelah penilaian ini; ruang pesan dan alamat perlu dipertahankan |

## 3. Tangkapan layar form dengan pesan kesalahan

![Form dengan tiga pesan kesalahan dan kotak alamat utuh](docs/form-error-netbeans.png)

## 4. Tangkapan layar Navigator yang memperlihatkan label pesan

![Navigator menampilkan lima label pesan dan statusLabel](docs/navigator-netbeans.png)

## 5. Jawaban eksperimen Praktikum 4

Jawaban di bawah berdasarkan event handler yang diimplementasikan. 

1. **Mengetik huruf pada NPM:** karakter ditolak. Kondisi `!Character.isDigit(evt.getKeyChar()) || penuh` memanggil `evt.consume()`. Variabel `penuh` mencegah karakter ke-11 ketika tidak ada teks yang sedang dipilih.
2. **Email `siti@`, lalu Tab:** setelah fokus meninggalkan email, `emailFieldFocusLost` memanggil `periksaEmail()`. Pesan `Format email belum benar, contoh: nama@contoh.com` tampil di `emailPesanLabel` dan isian diberi outline error.
3. **Nama kosong dilewati dengan Tab:** tidak ada pemeriksaan baru karena `namaLengkapFieldFocusLost` hanya memeriksa teks yang tidak blank. Isian kosong diperiksa saat Daftar ditekan, agar pengguna tidak langsung dibebani pesan ketika baru menelusuri form.
4. **Daftar ditekan saat form kosong dan persetujuan dicentang:** lima isian bermasalah ditandai (NPM, nama, prodi, email, HP). Status menunjukkan lima kesalahan dan fokus diarahkan ke `npmField`, urutan pertama dalam daftar kesalahan.
5. **Alt+N:** fokus berpindah ke `namaLengkapField`. `namaLengkapLabel.displayedMnemonic = N` menyediakan pintasan dan `namaLengkapLabel.labelFor = namaLengkapField` menentukan tujuannya.
6. **Batal lalu No:** data dan pilihan tetap ada karena `batal()` kembali tanpa menjalankan `kosongkan()` ketika jawaban bukan Yes. Yes mengosongkan form, menghapus semua pesan, memilih Mahasiswa, mengembalikan prodi ke pilihan awal, dan menonaktifkan Daftar.

## 6. Deklarasi penggunaan AI

Saya menggunakan ChatGPT untuk membantu memahami instruksi modul, mengembangkan validasi pada FormAnggotaPerpustakaan dari project sebelumnya, menyesuaikan berkas Java dan .form, membuat serta menguji kelas Validator, dan menyusun dokumentasi. ChatGPT juga membantu menyusun lembar peer review dan penilaian yang disetujui Randy Firmansyah menurut keterangan Fahrizal.