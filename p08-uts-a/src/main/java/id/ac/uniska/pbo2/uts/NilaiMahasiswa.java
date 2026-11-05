// Nama: Fahrizal Pratama
// NPM: 2410010545
package id.ac.uniska.pbo2.uts;

/** Data satu mahasiswa serta aturan perhitungan nilainya. */
public class NilaiMahasiswa {
    private final String npm, nama;
    private final int tugas, uts, uas;
    public NilaiMahasiswa(String npm, String nama, int tugas, int uts, int uas) {
        if (npm == null || !npm.matches("[0-9]{10}")) throw new IllegalArgumentException("NPM harus 10 digit angka");
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama wajib diisi");
        if (tugas < 0 || tugas > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100)
            throw new IllegalArgumentException("Nilai harus 0 sampai 100");
        this.npm = npm; this.nama = nama.strip();
        this.tugas = tugas; this.uts = uts; this.uas = uas;
    }
    public String getNpm() { return npm; }
    public String getNama() { return nama; }
    public int getTugas() { return tugas; }
    public int getUts() { return uts; }
    public int getUas() { return uas; }
    public double getNilaiAkhir() { return (30 * tugas + 30 * uts + 40 * uas) / 100.0; }
    public String getHurufMutu() {
        double akhir = getNilaiAkhir();
        if (akhir >= 80) return "A";
        if (akhir >= 75) return "B+";
        if (akhir >= 70) return "B";
        if (akhir >= 65) return "C+";
        if (akhir >= 60) return "C";
        if (akhir >= 40) return "D";
        return "E";
    }
}
