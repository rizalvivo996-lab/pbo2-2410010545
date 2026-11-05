// Nama: Fahrizal Pratama
// NPM: 2410010545
package id.ac.uniska.pbo2.uts;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menyimpan baris tabel; perhitungan tetap berada pada class data. */
public class NilaiTableModel extends AbstractTableModel {
    private final String[] kolom = {"NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};
    private final List<NilaiMahasiswa> daftar = new ArrayList<>();
    @Override public int getRowCount() { return daftar.size(); }
    @Override public int getColumnCount() { return kolom.length; }
    @Override public String getColumnName(int column) { return kolom[column]; }
    @Override public Class<?> getColumnClass(int column) {
        if (column >= 2 && column <= 4) return Integer.class;
        if (column == 5) return Double.class;
        return String.class;
    }
    @Override public Object getValueAt(int row, int column) {
        NilaiMahasiswa m = daftar.get(row);
        return switch (column) {
            case 0 -> m.getNpm(); case 1 -> m.getNama();
            case 2 -> m.getTugas(); case 3 -> m.getUts(); case 4 -> m.getUas();
            case 5 -> m.getNilaiAkhir(); case 6 -> m.getHurufMutu();
            default -> throw new IndexOutOfBoundsException("Kolom tidak tersedia");
        };
    }
    public boolean adaNpm(String npm) {
        return daftar.stream().anyMatch(m -> m.getNpm().equals(npm));
    }
    public void tambah(NilaiMahasiswa mahasiswa) {
        if (adaNpm(mahasiswa.getNpm())) throw new IllegalArgumentException("NPM sudah terdaftar");
        int baris = daftar.size(); daftar.add(mahasiswa); fireTableRowsInserted(baris, baris);
    }
    public double getRataRata() {
        return daftar.stream().mapToDouble(NilaiMahasiswa::getNilaiAkhir).average().orElse(0.0);
    }
}
