package id.ac.uniska.pbo2.p07;

import com.formdev.flatlaf.FlatLightLaf;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.table.TableRowSorter;

public class AplikasiKontak extends javax.swing.JFrame {
  private final KontakTableModel model = new KontakTableModel();
  private final TableRowSorter<KontakTableModel> sorter = new TableRowSorter<>(model);

  public AplikasiKontak() {
    initComponents();
    setTitle("Daftar Kontak");
    atasPanel.setBorder(BorderFactory.createEmptyBorder(12, 4, 8, 12));
    tabelPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
    statusLabel.setBorder(BorderFactory.createEmptyBorder(6, 12, 8, 12));
    cariField.putClientProperty("JTextField.placeholderText", "Cari nama, telepon, email");
    kontakTable.setRowSorter(sorter);
    sorter.setSortsOnUpdates(true);
    kontakTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    kontakTable.setRowHeight(28);
    kontakTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
    sorter.addRowSorterListener(
        e -> {
          perbaruiStatus();
          perbaruiTombol();
        });
    model.addTableModelListener(
        e ->
            SwingUtilities.invokeLater(
                () -> {
                  perbaruiStatus();
                  perbaruiTombol();
                }));
    isiContoh();
    perbaruiTombol();
    perbaruiStatus();
    setSize(860, 480);
    setMinimumSize(new java.awt.Dimension(760, 360));
    setLocationRelativeTo(null);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    atasPanel = new javax.swing.JPanel();
    tombolPanel = new javax.swing.JPanel();
    tambahButton = new javax.swing.JButton();
    ubahButton = new javax.swing.JButton();
    hapusButton = new javax.swing.JButton();
    cariField = new javax.swing.JTextField();
    tabelPanel = new javax.swing.JPanel();
    tabelScroll = new javax.swing.JScrollPane();
    kontakTable = new javax.swing.JTable();
    statusLabel = new javax.swing.JLabel();
    menuBar = new javax.swing.JMenuBar();
    fileMenu = new javax.swing.JMenu();
    keluarItem = new javax.swing.JMenuItem();
    kontakMenu = new javax.swing.JMenu();
    tambahItem = new javax.swing.JMenuItem();
    ubahItem = new javax.swing.JMenuItem();
    pemisah = new javax.swing.JPopupMenu.Separator();
    hapusItem = new javax.swing.JMenuItem();
    bantuanMenu = new javax.swing.JMenu();
    tentangItem = new javax.swing.JMenuItem();
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    getContentPane().setLayout(new java.awt.BorderLayout(8, 8));
    atasPanel.setLayout(new java.awt.BorderLayout(8, 8));
    tombolPanel.setLayout(new java.awt.FlowLayout(0, 8, 0));
    tambahButton.setText("Tambah");
    tambahButton.addActionListener(this::tambahButtonActionPerformed);
    tombolPanel.add(tambahButton);
    ubahButton.setText("Ubah");
    ubahButton.addActionListener(this::ubahButtonActionPerformed);
    tombolPanel.add(ubahButton);
    hapusButton.setText("Hapus");
    hapusButton.addActionListener(this::hapusButtonActionPerformed);
    tombolPanel.add(hapusButton);
    atasPanel.add(tombolPanel, java.awt.BorderLayout.WEST);
    cariField.setColumns(22);
    cariField.setToolTipText("Cari nama, telepon, atau email");
    cariField.addKeyListener(
        new java.awt.event.KeyAdapter() {
          public void keyReleased(java.awt.event.KeyEvent evt) {
            cariFieldKeyReleased(evt);
          }
        });
    atasPanel.add(cariField, java.awt.BorderLayout.EAST);
    getContentPane().add(atasPanel, java.awt.BorderLayout.NORTH);
    tabelPanel.setLayout(new java.awt.BorderLayout(8, 8));
    kontakTable.setModel(model);
    kontakTable.addMouseListener(
        new java.awt.event.MouseAdapter() {
          public void mouseClicked(java.awt.event.MouseEvent evt) {
            kontakTableMouseClicked(evt);
          }
        });
    tabelScroll.setViewportView(kontakTable);
    tabelPanel.add(tabelScroll, java.awt.BorderLayout.CENTER);
    getContentPane().add(tabelPanel, java.awt.BorderLayout.CENTER);
    statusLabel.setText(" ");
    getContentPane().add(statusLabel, java.awt.BorderLayout.SOUTH);
    fileMenu.setText("File");
    fileMenu.setMnemonic(70);
    keluarItem.setText("Keluar");
    keluarItem.addActionListener(this::keluarItemActionPerformed);
    fileMenu.add(keluarItem);
    menuBar.add(fileMenu);
    kontakMenu.setText("Kontak");
    kontakMenu.setMnemonic(75);
    tambahItem.setText("Tambah");
    tambahItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke("ctrl N"));
    tambahItem.addActionListener(this::tambahItemActionPerformed);
    kontakMenu.add(tambahItem);
    ubahItem.setText("Ubah");
    ubahItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke("ctrl E"));
    ubahItem.addActionListener(this::ubahItemActionPerformed);
    kontakMenu.add(ubahItem);
    kontakMenu.add(pemisah);
    hapusItem.setText("Hapus");
    hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke("ctrl D"));
    hapusItem.addActionListener(this::hapusItemActionPerformed);
    kontakMenu.add(hapusItem);
    menuBar.add(kontakMenu);
    bantuanMenu.setText("Bantuan");
    bantuanMenu.setMnemonic(66);
    tentangItem.setText("Tentang");
    tentangItem.addActionListener(this::tentangItemActionPerformed);
    bantuanMenu.add(tentangItem);
    menuBar.add(bantuanMenu);
    setJMenuBar(menuBar);
    pack();
  } // </editor-fold>//GEN-END:initComponents

  private void tambahButtonActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_tambahButtonActionPerformed
    tambah();
  } //GEN-LAST:event_tambahButtonActionPerformed

  private void ubahButtonActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_ubahButtonActionPerformed
    ubah();
  } //GEN-LAST:event_ubahButtonActionPerformed

  private void hapusButtonActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_hapusButtonActionPerformed
    hapus();
  } //GEN-LAST:event_hapusButtonActionPerformed

  private void cariFieldKeyReleased(
      java.awt.event.KeyEvent evt) { //GEN-FIRST:event_cariFieldKeyReleased
    saring();
  } //GEN-LAST:event_cariFieldKeyReleased

  private void kontakTableMouseClicked(
      java.awt.event.MouseEvent evt) { //GEN-FIRST:event_kontakTableMouseClicked
    if (evt.getClickCount() == 2 && kontakTable.getSelectedRow() >= 0) ubah();
  } //GEN-LAST:event_kontakTableMouseClicked

  private void keluarItemActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_keluarItemActionPerformed
    dispose();
  } //GEN-LAST:event_keluarItemActionPerformed

  private void tambahItemActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_tambahItemActionPerformed
    tambah();
  } //GEN-LAST:event_tambahItemActionPerformed

  private void ubahItemActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_ubahItemActionPerformed
    ubah();
  } //GEN-LAST:event_ubahItemActionPerformed

  private void hapusItemActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_hapusItemActionPerformed
    hapus();
  } //GEN-LAST:event_hapusItemActionPerformed

  private void tentangItemActionPerformed(
      java.awt.event.ActionEvent evt) { //GEN-FIRST:event_tentangItemActionPerformed
    JOptionPane.showMessageDialog(
        this,
        "AplikasiKontak\nFahrizal Pratama - 2410010545 - 5B",
        "Tentang",
        JOptionPane.INFORMATION_MESSAGE);
  } //GEN-LAST:event_tentangItemActionPerformed

  private void isiContoh() {
    model.tambah(new Kontak("Siti Rahmah", "081234567890", "siti@contoh.com", Kategori.KAMPUS));
    model.tambah(new Kontak("Budi Santoso", "082112345678", "budi@contoh.com", Kategori.TEMAN));
    model.tambah(new Kontak("Ahmad Fauzi", "085398765432", "", Kategori.KELUARGA));
    model.tambah(new Kontak("Nur Aisyah", "081355512345", "aisyah@contoh.com", Kategori.KAMPUS));
    model.tambah(new Kontak("Rizky Pratama", "087812341234", "rizky@contoh.com", Kategori.KERJA));
  }

  private void saring() {
    String kata = cariField.getText().trim();
    sorter.setRowFilter(
        kata.isEmpty() ? null : RowFilter.regexFilter("(?i)" + Pattern.quote(kata), 0, 1, 2));
    perbaruiStatus();
    perbaruiTombol();
  }

  private int barisTerpilih() {
    int baris = kontakTable.getSelectedRow();
    return baris < 0 ? -1 : kontakTable.convertRowIndexToModel(baris);
  }

  private void tambah() {
    Kontak data = new DialogKontak(this, "Tambah Kontak", null).tampilkan();
    if (data != null) {
      model.tambah(data);
      perbaruiStatus();
    }
  }

  private void ubah() {
    int baris = barisTerpilih();
    if (baris < 0) return;
    Kontak data = new DialogKontak(this, "Ubah Kontak", model.get(baris)).tampilkan();
    if (data != null) {
      model.ubah(baris, data);
      perbaruiStatus();
    }
  }

  private void hapus() {
    int baris = barisTerpilih();
    if (baris < 0) return;
    String nama = model.get(baris).nama();
    int jawab =
        JOptionPane.showConfirmDialog(
            this,
            "Hapus Kontak " + nama + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
    if (jawab == JOptionPane.YES_OPTION) {
      model.hapus(baris);
      perbaruiStatus();
    }
  }

  private void perbaruiTombol() {
    boolean ada = kontakTable.getSelectedRow() >= 0;
    ubahButton.setEnabled(ada);
    hapusButton.setEnabled(ada);
    ubahItem.setEnabled(ada);
    hapusItem.setEnabled(ada);
  }

  private void perbaruiStatus() {
    statusLabel.setText(
        "Menampilkan "
            + kontakTable.getRowCount()
            + " dari "
            + model.getRowCount()
            + " kontak"
            + "");
  }

  public static void main(String[] args) {
    FlatLightLaf.setup();
    SwingUtilities.invokeLater(() -> new AplikasiKontak().setVisible(true));
  }

  // Variables declaration - do not modify//GEN-BEGIN:variables
  private javax.swing.JPanel atasPanel;
  private javax.swing.JPanel tombolPanel;
  private javax.swing.JButton tambahButton;
  private javax.swing.JButton ubahButton;
  private javax.swing.JButton hapusButton;
  private javax.swing.JTextField cariField;
  private javax.swing.JPanel tabelPanel;
  private javax.swing.JScrollPane tabelScroll;
  private javax.swing.JTable kontakTable;
  private javax.swing.JLabel statusLabel;
  private javax.swing.JMenuBar menuBar;
  private javax.swing.JMenu fileMenu;
  private javax.swing.JMenuItem keluarItem;
  private javax.swing.JMenu kontakMenu;
  private javax.swing.JMenuItem tambahItem;
  private javax.swing.JMenuItem ubahItem;
  private javax.swing.JPopupMenu.Separator pemisah;
  private javax.swing.JMenuItem hapusItem;
  private javax.swing.JMenu bantuanMenu;
  private javax.swing.JMenuItem tentangItem;
  // End of variables declaration//GEN-END:variables
}
