package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan. Hanya membaca data, tidak pernah mengubahnya. */
public interface LaporanDao {

    /** Peminjaman yang belum dikembalikan, diurutkan dari jatuh tempo paling awal. */
    List<BarisLaporan> peminjamanAktif();

    /** Peminjaman dalam rentang tanggal pinjam. Terlambat dihitung terhadap tanggal acuan. */
    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai, StatusPeminjaman status,
            LocalDate acuan);

    /** Jumlah peminjaman dan total denda setiap buku dalam rentang tanggal pinjam. */
    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
