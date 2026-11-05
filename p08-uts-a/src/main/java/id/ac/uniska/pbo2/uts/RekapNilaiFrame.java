// Nama: Fahrizal Pratama
// NPM: 2410010545
package id.ac.uniska.pbo2.uts;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.Locale;

/** JFrame dengan metadata GUI Builder pada RekapNilaiFrame.form. */
public class RekapNilaiFrame extends javax.swing.JFrame {
    private final NilaiTableModel model = new NilaiTableModel();
    private static final Locale INDONESIA = Locale.forLanguageTag("id-ID");
    public RekapNilaiFrame() {
        initComponents();
        tblNilai.setModel(model);
        tblNilai.setRowHeight(28);
        tblNilai.setAutoCreateRowSorter(true);
        tblNilai.getColumnModel().getColumn(0).setPreferredWidth(130);
        tblNilai.getColumnModel().getColumn(1).setPreferredWidth(190);
        tblNilai.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override protected void setValue(Object value) {
                setHorizontalAlignment(RIGHT);
                setText(value instanceof Number ? String.format(INDONESIA, "%.2f", ((Number) value).doubleValue()) : "");
            }
        });
        getRootPane().setDefaultButton(btnSimpan);
        setSize(850, 620);
        setMinimumSize(new java.awt.Dimension(700, 540));
        setLocationRelativeTo(null);
        bersihkanForm();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelUtama = new javax.swing.JPanel();
        panelAtas = new javax.swing.JPanel();
        panelForm = new javax.swing.JPanel();
        lblNpm = new javax.swing.JLabel();
        txtNpm = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblTugas = new javax.swing.JLabel();
        txtTugas = new javax.swing.JTextField();
        lblUts = new javax.swing.JLabel();
        txtUts = new javax.swing.JTextField();
        lblUas = new javax.swing.JLabel();
        txtUas = new javax.swing.JTextField();
        panelAksi = new javax.swing.JPanel();
        lblError = new javax.swing.JLabel();
        panelTombol = new javax.swing.JPanel();
        btnSimpan = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        scrollTabel = new javax.swing.JScrollPane();
        tblNilai = new javax.swing.JTable();
        lblRingkasan = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Rekap Nilai Mahasiswa");

        panelUtama.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panelUtama.setLayout(new java.awt.BorderLayout(8, 10));

        panelAtas.setLayout(new java.awt.BorderLayout(8, 10));

        panelForm.setLayout(new java.awt.GridLayout(5, 2, 12, 8));

        lblNpm.setText("NPM:");
        panelForm.add(lblNpm);

        txtNpm.setColumns(20);
        panelForm.add(txtNpm);

        lblNama.setText("Nama:");
        panelForm.add(lblNama);

        txtNama.setColumns(20);
        panelForm.add(txtNama);

        lblTugas.setText("Nilai Tugas:");
        panelForm.add(lblTugas);

        txtTugas.setColumns(20);
        panelForm.add(txtTugas);

        lblUts.setText("Nilai UTS:");
        panelForm.add(lblUts);

        txtUts.setColumns(20);
        panelForm.add(txtUts);

        lblUas.setText("Nilai UAS:");
        panelForm.add(lblUas);

        txtUas.setColumns(20);
        panelForm.add(txtUas);

        panelAtas.add(panelForm, java.awt.BorderLayout.CENTER);

        panelAksi.setLayout(new java.awt.BorderLayout(8, 10));

        lblError.setText(" ");
        lblError.setForeground(new java.awt.Color(192, 32, 32));
        panelAksi.add(lblError, java.awt.BorderLayout.NORTH);

        panelTombol.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        panelTombol.add(btnSimpan);

        btnBersihkan.setText("Bersihkan");
        btnBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihkanActionPerformed(evt);
            }
        });
        panelTombol.add(btnBersihkan);

        panelAksi.add(panelTombol, java.awt.BorderLayout.SOUTH);

        panelAtas.add(panelAksi, java.awt.BorderLayout.SOUTH);

        panelUtama.add(panelAtas, java.awt.BorderLayout.NORTH);

        tblNilai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTabel.setViewportView(tblNilai);

        panelUtama.add(scrollTabel, java.awt.BorderLayout.CENTER);

        lblRingkasan.setText("Jumlah mahasiswa: 0, rata-rata nilai akhir: 0,00");
        panelUtama.add(lblRingkasan, java.awt.BorderLayout.SOUTH);

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
        bersihkanForm();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void tampilkanError(String pesan, JTextField isian) {
        lblError.setText(pesan);
        isian.requestFocusInWindow();
        isian.selectAll();
    }
    private Integer bacaNilai(JTextField isian, String namaNilai) {
        String teks = isian.getText().strip();
        if (teks.matches("[0-9]{1,3}")) {
            int nilai = Integer.parseInt(teks);
            if (nilai <= 100) return nilai;
        }
        tampilkanError("Nilai " + namaNilai + " harus angka bulat 0 sampai 100", isian);
        return null;
    }
    private void simpanData() {
        String npm = txtNpm.getText().strip();
        if (!npm.matches("[0-9]{10}")) {
            tampilkanError("NPM harus 10 digit angka", txtNpm); return;
        }
        if (model.adaNpm(npm)) {
            tampilkanError("NPM " + npm + " sudah terdaftar", txtNpm); return;
        }
        String nama = txtNama.getText().strip();
        if (nama.isBlank()) { tampilkanError("Nama wajib diisi", txtNama); return; }
        Integer tugas = bacaNilai(txtTugas, "Tugas"); if (tugas == null) return;
        Integer uts = bacaNilai(txtUts, "UTS"); if (uts == null) return;
        Integer uas = bacaNilai(txtUas, "UAS"); if (uas == null) return;
        model.tambah(new NilaiMahasiswa(npm, nama, tugas, uts, uas));
        lblRingkasan.setText(String.format(INDONESIA,
            "Jumlah mahasiswa: %d, rata-rata nilai akhir: %.2f", model.getRowCount(), model.getRataRata()));
        bersihkanForm();
    }
    private void bersihkanForm() {
        txtNpm.setText(""); txtNama.setText(""); txtTugas.setText("");
        txtUts.setText(""); txtUas.setText(""); lblError.setText(" ");
        txtNpm.requestFocusInWindow();
    }
    public static void main(String[] args) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new RekapNilaiFrame().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihkan;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNpm;
    private javax.swing.JLabel lblRingkasan;
    private javax.swing.JLabel lblTugas;
    private javax.swing.JLabel lblUas;
    private javax.swing.JLabel lblUts;
    private javax.swing.JPanel panelAksi;
    private javax.swing.JPanel panelAtas;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelTombol;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JScrollPane scrollTabel;
    private javax.swing.JTable tblNilai;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNpm;
    private javax.swing.JTextField txtTugas;
    private javax.swing.JTextField txtUas;
    private javax.swing.JTextField txtUts;
    // End of variables declaration//GEN-END:variables
}
