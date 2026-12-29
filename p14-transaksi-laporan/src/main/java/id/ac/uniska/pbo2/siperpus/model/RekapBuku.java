package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris rekap hasil GROUP BY: jumlah peminjaman dan total denda sebuah buku. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
