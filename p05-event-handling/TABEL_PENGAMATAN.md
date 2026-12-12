| No | Tindakan | Event yang tercatat |
|:-:|:------|:------------------|
| 1 | Arahkan kursor ke tombol, lalu jauhkan | MouseEvent kursor masuk ke tombol, lalu MouseEvent kursor keluar dari tombol |
| 2 | Klik tombol Klik saya | MouseEvent kursor masuk ke tombol, ActionEvent tombol diklik, lalu MouseEvent kursor keluar dari tombol waktu kursor dijauhkan |
| 3 | Centang lalu hapus centang Aktifkan fitur | ItemEvent kotak dicentang, lalu ItemEvent centang dihapus |
| 4 | Ganti pilihan dari Pagi menjadi Malam | Cuma satu baris, ItemEvent memilih Malam, karena pilihan lama (DESELECTED) gak dicatat |
| 5 | Klik isian, lalu ketik kata "abc" | FocusEvent isian mendapat fokus, lalu KeyEvent mengetik huruf a, b, dan c (tiga baris) |
| 6 | Klik tombol setelah mengetik di isian | MouseEvent kursor masuk ke tombol, ActionEvent tombol diklik, lalu FocusEvent isian kehilangan fokus |
