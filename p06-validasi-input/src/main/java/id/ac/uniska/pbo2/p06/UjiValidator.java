package id.ac.uniska.pbo2.p06;

/** Pengujian console seperti Modul P06, termasuk aturan tambahan Latihan Mandiri. */
public class UjiValidator {
    private static int gagal = 0;
    private static int jumlah = 0;
    private static void cek(String nama, String hasil, boolean harusValid) {
        jumlah++;
        boolean valid = (hasil == null);
        if (valid != harusValid) { gagal++; }
        String status = (valid == harusValid) ? "SESUAI " : "SALAH ";
        System.out.println(status + nama + ": " + (valid ? "valid" : hasil));
    }
    public static void main(String[] args) {
        gagal = 0; jumlah = 0;
        cek("NPM kosong", Validator.npm(""), false);
        cek("NPM 5 digit", Validator.npm("12345"), false);
        cek("NPM berisi huruf", Validator.npm("24100101ab"), false);
        cek("NPM benar", Validator.npm("2410010123"), true);
        cek("Nama terlalu pendek", Validator.nama("Al"), false);
        cek("Nama benar", Validator.nama("Siti Rahmah"), true);
        cek("Email tanpa domain", Validator.email("siti@"), false);
        cek("Email benar", Validator.email("siti.rahmah@uniska-bjm.ac.id"), true);
        cek("Nomor HP terlalu pendek", Validator.nomorHp("0812"), false);
        cek("Nomor HP diawali 62", Validator.nomorHp("6281234567890"), false);
        cek("Nomor HP 12 digit", Validator.nomorHp("081234567890"), true);
        cek("Nama berisi angka", Validator.nama("Fahrizal123"), false);
        cek("Nama berisi digit Unicode", Validator.nama("Fahrizal\u0661"), false);
        cek("Nama hanya spasi", Validator.nama("   "), false);
        cek("Nama null", Validator.nama(null), false);
        cek("Nama tiga huruf", Validator.nama("Adi"), true);
        cek("Nama dengan spasi tepi", Validator.nama("  Fahrizal Pratama  "), true);
        cek("NPM null", Validator.npm(null), false);
        cek("NPM 11 digit dari paste", Validator.npm("24100105450"), false);
        cek("NPM milik mahasiswa", Validator.npm("2410010545"), true);
        cek("NPM spasi tengah", Validator.npm("24100 0545"), false);
        cek("Email kosong", Validator.email(""), false);
        cek("Email null", Validator.email(null), false);
        cek("Email tanpa titik domain", Validator.email("nama@contoh"), false);
        cek("Email dengan tag", Validator.email("nama+kuliah@contoh.com"), true);
        cek("HP null", Validator.nomorHp(null), false);
        cek("HP kosong", Validator.nomorHp(""), false);
        cek("HP minimum 10 digit", Validator.nomorHp("0812345678"), true);
        cek("HP maksimum 13 digit", Validator.nomorHp("0812345678901"), true);
        cek("HP 14 digit dari paste", Validator.nomorHp("08123456789012"), false);
        cek("HP berisi huruf dari paste", Validator.nomorHp("08123abc890"), false);
        System.out.println();
        if (gagal == 0) {
            System.out.println("Semua aturan bekerja sesuai harapan (" + jumlah + " kasus)");
        } else {
            throw new AssertionError(gagal + " aturan belum sesuai dari " + jumlah + " kasus");
        }
    }
}
