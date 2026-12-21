/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package id.ac.polinema.sidripp.ui;

import id.ac.polinema.sidripp.model.AktivitasStok;
import id.ac.polinema.sidripp.model.Produk;
import id.ac.polinema.sidripp.model.StockOpname;
import id.ac.polinema.sidripp.model.StokMasuk;
import id.ac.polinema.sidripp.model.User;
import id.ac.polinema.sidripp.repository.MutasiRepository;
import id.ac.polinema.sidripp.repository.ProdukRepository;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DialogInputMutasi extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogInputMutasi.class.getName());

    private String jenisAktivitas;
    private User userAktif;
    private ProdukRepository produkRepository;
    private MutasiRepository mutasiRepository;

    public DialogInputMutasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public DialogInputMutasi(java.awt.Frame parent, String jenisAktivitas, User userAktif, ProdukRepository produkRepo, MutasiRepository mutasiRepo) {
        super(parent, true);
        initComponents();
        this.jenisAktivitas = jenisAktivitas;
        this.userAktif = userAktif;
        this.produkRepository = produkRepo;
        this.mutasiRepository = mutasiRepo;
        produkCombo.addActionListener(this::produkComboActionPerformed);
        configureDialog(parent);
        loadProdukCombo();
        
        ((javax.swing.JComponent) getContentPane()).setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(java.awt.Color.GRAY, 1),
                        javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20)
                )
        );
        setSize(450, 280);
        setLocationRelativeTo(getParent());
    }

    private void configureDialog(java.awt.Frame parent) {
        if ("STOK_MASUK".equals(this.jenisAktivitas)) {
            setTitle("Input Stok Masuk");
            jumlahLabel.setText("Jumlah Masuk:");
        } else if ("STOCK_OPNAME".equals(this.jenisAktivitas)) {
            setTitle("Input Stock Opname");
            jumlahLabel.setText("Stok Fisik Aktual:");
        }
        setResizable(false);
        pack();
        setLocationRelativeTo(parent);
    }

    private void loadProdukCombo() {
        produkCombo.removeAllItems();
        try {
            for (Produk p : produkRepository.getAllAsMap().values()) {
                produkCombo.addItem(p);
            }
            updateLabelStok();
        } catch (SQLException e) {
            System.err.println("Log DB (loadProdukCombo): " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Daftar produk tidak dapat dimuat karena gangguan koneksi penyimpanan data. Pastikan layanan database sudah aktif, lalu tutup dan buka kembali jendela ini.",
                    "Gangguan Koneksi Data",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateLabelStok() {
        Produk selected = (Produk) produkCombo.getSelectedItem();
        if (selected != null) {
            stokSaatIniValueLabel.setText(String.valueOf(selected.getStokAktual()));
        } else {
            stokSaatIniValueLabel.setText("0");
        }
    }

    private void produkComboActionPerformed(java.awt.event.ActionEvent evt) {
        updateLabelStok();
    }

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {
        Produk produkTerpilih = (Produk) produkCombo.getSelectedItem();
        if (produkTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Belum ada produk yang dipilih. Silakan pilih salah satu produk dari daftar terlebih dahulu.",
                    "Data Belum Lengkap",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int nilaiInput;
        try {
            nilaiInput = Integer.parseInt(jumlahField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah yang dimasukkan harus berupa angka bulat (contoh: 10). Silakan perbaiki isian Anda tanpa huruf atau tanda baca.",
                    "Format Angka Salah",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if ("STOK_MASUK".equals(jenisAktivitas) && nilaiInput <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah stok masuk harus lebih dari 0. Silakan masukkan angka minimal 1.",
                    "Jumlah Tidak Sesuai",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if ("STOCK_OPNAME".equals(jenisAktivitas) && nilaiInput < 0) {
            JOptionPane.showMessageDialog(this,
                    "Stok fisik aktual tidak boleh kurang dari 0. Silakan periksa kembali hasil hitungan fisik dan masukkan angka 0 atau lebih.",
                    "Jumlah Tidak Sesuai",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String keterangan = keteranganField.getText().trim();
        AktivitasStok aktivitas = "STOK_MASUK".equals(jenisAktivitas)
                ? new StokMasuk(produkTerpilih, userAktif, nilaiInput, keterangan)
                : new StockOpname(produkTerpilih, userAktif, nilaiInput, keterangan);

        try {
            mutasiRepository.save(aktivitas);
            JOptionPane.showMessageDialog(this,
                    "Data mutasi stok berhasil disimpan!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (SQLException ex) {
            System.err.println("Log DB (simpanMutasi): " + ex.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Data mutasi stok gagal disimpan karena gangguan koneksi penyimpanan data. Pastikan layanan database sudah aktif lalu klik Simpan kembali.",
                    "Gangguan Koneksi Data",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        formPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        produkCombo = new javax.swing.JComboBox<>();
        jumlahLabel = new javax.swing.JLabel();
        jumlahField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        stokSaatIniValueLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        keteranganField = new javax.swing.JTextField();
        buttonsPanel = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        formPanel.setLayout(new java.awt.GridLayout(4, 2, 8, 8));

        jLabel1.setText("Pilih Produk :");
        formPanel.add(jLabel1);

        formPanel.add(produkCombo);

        jumlahLabel.setText("Jumlah Masuk : ");
        formPanel.add(jumlahLabel);

        jumlahField.addActionListener(this::jumlahFieldActionPerformed);
        formPanel.add(jumlahField);

        jLabel2.setText("Stok saat ini :");
        formPanel.add(jLabel2);

        stokSaatIniValueLabel.setText("0");
        formPanel.add(stokSaatIniValueLabel);

        jLabel3.setText("Keterangan : ");
        formPanel.add(jLabel3);
        formPanel.add(keteranganField);

        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        buttonsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        jButton1.setText("Simpan");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        buttonsPanel.add(jButton1);

        jButton2.setText("Batal");
        jButton2.addActionListener(this::jButton2ActionPerformed);
        buttonsPanel.add(jButton2);

        getContentPane().add(buttonsPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        simpanButtonActionPerformed(evt);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jumlahFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jumlahFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jumlahFieldActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogInputMutasi dialog = new DialogInputMutasi(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField jumlahField;
    private javax.swing.JLabel jumlahLabel;
    private javax.swing.JTextField keteranganField;
    private javax.swing.JComboBox<Produk> produkCombo;
    private javax.swing.JLabel stokSaatIniValueLabel;
    // End of variables declaration//GEN-END:variables
}
