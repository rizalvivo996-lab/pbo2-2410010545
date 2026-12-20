# P13 - Exception Handling dan Unit Test (SiPerpus)

Fahrizal Pratama - 2410010545  
Kelas 5B

Proyek Maven `p13-exception-junit` berisi aturan bisnis peminjaman buku (`PeminjamanService`), custom exception `AturanPeminjamanException`, logging dengan `java.util.logging`, validator isian form, dan unit test JUnit 5. `Buku`, `BukuDao`, dan `BukuDaoMemori` disalin dari proyek `p10-mvc-siperpus`. Semua test memakai DAO di memori, jadi tidak perlu MySQL.

## Latihan mandiri: method `perpanjang`

Method `perpanjang(int peminjamanId, LocalDate tanggal)` ditambahkan di `PeminjamanService`. Urutan pemeriksaannya:

1. Peminjaman tidak ditemukan: "Data peminjaman tidak ditemukan."
2. Buku sudah dikembalikan: "Buku pada peminjaman ini sudah dikembalikan, jadi tidak dapat diperpanjang."
3. Tanggal perpanjangan sudah lewat jatuh tempo: "Peminjaman sudah lewat jatuh tempo ... Kembalikan buku dan bayar denda terlebih dahulu."
4. Sudah pernah diperpanjang (selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari, sesuai petunjuk modul): "Peminjaman ini sudah pernah diperpanjang. Perpanjangan hanya boleh satu kali."

Kalau semua lolos, jatuh tempo ditambah 7 hari, disimpan lewat `peminjamanDao.ubah`, dan dicatat ke log dengan level INFO. File `PerpanjanganTest.java` disalin apa adanya dari Bahan Kode 13 dan tidak diubah.

## Hasil test

Run → Test Project di NetBeans: **33 test lulus** (12 `PeminjamanServiceTest`, 4 `PerpanjanganTest`, 17 `ValidatorTest`), BUILD SUCCESS.

![Test Results 33 test lulus](screenshots/test-results-33-lulus.png)

## Catatan eksperimen Praktikum 6

Setiap eksperimen dikerjakan satu per satu, lalu Test Project dijalankan. Setelah dicatat, kode dikembalikan seperti semula. Setelah eksperimen keempat, test dijalankan lagi dan hasilnya kembali 33 test lulus.

1. **`DENDA_PER_HARI` diubah menjadi 2000.**
   Hasil: 30 lulus, 3 gagal, semuanya di `PeminjamanServiceTest`:
   - `hitungDendaSesuaiHariTerlambat [3]` (terlambat 1 hari): `expected: <1000> but was: <2000>`
   - `hitungDendaSesuaiHariTerlambat [4]` (terlambat 5 hari): `expected: <5000> but was: <10000>`
   - `kembaliTerlambatDikenaiDenda` (terlambat 3 hari): `expected: <3000> but was: <6000>`

   Yang gagal cuma test yang ada keterlambatannya, jadi dendanya jadi dua kali lipat. Test dengan denda 0 (tepat waktu atau kembali lebih awal) tetap lulus karena 0 × 2000 tetap 0. Artinya test ini menjaga aturan tarif Rp1.000 per hari. Kalau tarifnya memang mau diganti, test-nya juga harus ikut diperbarui.

2. **Di `hitungDenda`, `Math.max(0, hariTerlambat) * DENDA_PER_HARI` diganti `hariTerlambat * DENDA_PER_HARI`.**
   Hasil: 32 lulus, 1 gagal: `hitungDendaSesuaiHariTerlambat [1]` (kembali 2 hari sebelum jatuh tempo) dengan pesan `expected: <0> but was: <-2000>`.
   Tanpa `Math.max`, pengembalian sebelum jatuh tempo menghasilkan selisih hari negatif, jadi dendanya jadi minus Rp2.000. Itu sama saja perpustakaan membayar anggota. Test lain tetap lulus karena selisihnya 0 atau positif. Kegagalan ini menunjukkan `Math.max(0, ...)` dibutuhkan supaya denda tidak pernah negatif.

3. **Di `kembalikan`, pemeriksaan `sudahKembali()` dijadikan komentar.**
   Hasil: 32 lulus, 1 gagal: `kembalikanDuaKaliDitolak` dengan pesan `Expected ...AturanPeminjamanException to be thrown, but nothing was thrown.`
   Tanpa pemeriksaan itu, buku yang sudah dikembalikan bisa dikembalikan lagi tanpa ditolak, dan stoknya ikut bertambah lagi. Test ini menangkap bug "stok bertambah dua kali" sebelum sampai ke pengguna.

4. **Anotasi `@BeforeEach` di `PeminjamanServiceTest` dihapus.**
   Hasil: 25 lulus, 1 gagal, 7 error. Tujuh test error karena `NullPointerException`, misalnya `Cannot invoke "...BukuDaoMemori.tambah(...)" because "this.bukuDao" is null` dan `because "this.anggota" is null`. Satu test (`pinjamDitolakJikaAnggotaTidakAda`) gagal dengan pesan `Unexpected exception type thrown, expected: <AturanPeminjamanException> but was: <NullPointerException>`.
   Tanpa `@BeforeEach`, method `siapkanData()` tidak pernah dipanggil JUnit, jadi `bukuDao`, `service`, `buku`, dan `anggota` tetap `null`. Yang tetap lulus cuma 4 test `hitungDenda` di kelas ini (karena memanggil method static dan tidak memakai field) serta `PerpanjanganTest` dan `ValidatorTest` yang punya persiapan sendiri. Perbedaan "failure" dan "error" juga kelihatan di sini: failure berarti assertion tidak terpenuhi, sedangkan error berarti test berhenti karena exception yang tidak diharapkan.

## Deklarasi penggunaan AI

Saya memakai Claude (Anthropic) untuk membaca Modul 13, membuat proyek `p13-exception-junit` dan menuliskan kode sesuai modul, serta menulis method `perpanjang` sampai keempat test latihan lulus tanpa mengubah file test.