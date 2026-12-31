/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package perpustakaanxii2;

import java.sql.Connection;
import java.sql.PreparedStatement; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TransaksiKembali extends javax.swing.JFrame {
   Connection connection;
    Statement statement;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TransaksiKembali.class.getName());

    public TransaksiKembali() {
        initComponents();
        setTitle("Transaksi Kembali"); 
        setLocationRelativeTo(null); 

        try {
            connection = config.configDB(); 
            statement = connection.createStatement(); 
        } catch (SQLException e) { 
            JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
        }

        loadData();
        kosong(); 
        idtransaksi.setEditable(true);
        transaksikembali.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                transaksikembaliMouseClicked(evt);
            }
        });
    }

    private void loadData() {
        DefaultTableModel model = new DefaultTableModel(); 
        model.addColumn("ID Pengembalian"); 
        model.addColumn("ID Transaksi");
        model.addColumn("Keterangan");
        model.addColumn("Status Pengembalian");

        try {
            String sql = "SELECT * FROM pengembalian"; 
            ResultSet res = statement.executeQuery(sql); 
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_pengembalian"),  
                    res.getString("id_transaksi"),
                    res.getString("keterangan"),
                    res.getString("status_pengembalian")
                });
            }
            transaksikembali.setModel(model); 
        } catch (SQLException e) { 
            JOptionPane.showMessageDialog(null, "Gagal Load Data: " + e.getMessage());
        }
    }

    private void kosong() {
        idtransaksi.setText("");
        catatan.setText("");
        Statuspengembalian.setSelectedIndex(0);
        kosongkanDetail();
    }

    private void kosongkanDetail() {
        idanggota.setText("");
        nama.setText("");
        judulbuku.setText("");
        tglpinjam.setText("");
        tglkembali.setText("");
    }   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Nama = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        idanggota = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        nama = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        judulbuku = new javax.swing.JTextField();
        idtransaksi = new javax.swing.JTextField();
        tglpinjam = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        transaksikembali = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        tglkembali = new javax.swing.JTextField();
        btnHapus = new javax.swing.JButton();
        btnTambah = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        Statuspengembalian = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cari1 = new javax.swing.JButton();
        catatan = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(175, 184, 213));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Nama.setText("Nama");
        jPanel1.add(Nama, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 210, 77, 20));

        jLabel4.setText("Judul Buku");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 250, 77, 20));

        jLabel5.setText("Tanggal kembali");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 110, 20));

        idanggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idanggotaActionPerformed(evt);
            }
        });
        jPanel1.add(idanggota, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, 322, -1));

        jLabel1.setText("ID Transaksi");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 130, 77, 20));

        nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                namaActionPerformed(evt);
            }
        });
        jPanel1.add(nama, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 210, 322, -1));

        jLabel7.setText("Tanggal Pinjam");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 290, 100, 20));

        jLabel2.setText("NIS");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 170, 65, 20));

        judulbuku.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                judulbukuActionPerformed(evt);
            }
        });
        jPanel1.add(judulbuku, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 250, 322, -1));

        idtransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idtransaksiActionPerformed(evt);
            }
        });
        jPanel1.add(idtransaksi, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, 322, -1));

        tglpinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tglpinjamActionPerformed(evt);
            }
        });
        jPanel1.add(tglpinjam, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 290, 322, -1));

        transaksikembali.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        transaksikembali.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                transaksikembaliMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(transaksikembali);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 490, 760, 180));

        jLabel6.setText("Catatan");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 370, 77, -1));

        tglkembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tglkembaliActionPerformed(evt);
            }
        });
        jPanel1.add(tglkembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 330, 322, -1));

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });
        jPanel1.add(btnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 440, -1, -1));

        btnTambah.setText("SIMPAN");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });
        jPanel1.add(btnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 440, -1, -1));

        btnKeluar.setText("KELUAR");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });
        jPanel1.add(btnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 440, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        jPanel1.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 440, -1, -1));

        Statuspengembalian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dikembalikan (Baik)", "Rusak", "Hilang" }));
        jPanel1.add(Statuspengembalian, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 370, -1, -1));

        jLabel3.setText("Status Pengembalian");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 370, -1, -1));

        cari1.setText("CARI");
        cari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cari1ActionPerformed(evt);
            }
        });
        jPanel1.add(cari1, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 130, -1, -1));

        catatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                catatanActionPerformed(evt);
            }
        });
        jPanel1.add(catatan, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 370, 171, 43));

        jPanel2.setBackground(new java.awt.Color(0, 51, 153));

        jLabel9.setFont(new java.awt.Font("Rockwell", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("DATA KEMBALI");

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/perpustakaanxii2/Abs.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(437, 437, 437)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(949, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 25, Short.MAX_VALUE)
                .addComponent(jLabel11))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1700, 100));
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-70, 30, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/perpustakaanxii2/bluey.png"))); // NOI18N
        jLabel10.setText("jLabel10");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1720, 790));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1706, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void idanggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idanggotaActionPerformed
      nama.requestFocus();

    }//GEN-LAST:event_idanggotaActionPerformed

    private void namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_namaActionPerformed
        judulbuku.requestFocus();

    }//GEN-LAST:event_namaActionPerformed

    private void judulbukuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_judulbukuActionPerformed
        tglpinjam.requestFocus();

    }//GEN-LAST:event_judulbukuActionPerformed

    private void idtransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idtransaksiActionPerformed
    cari1.requestFocus();
    }//GEN-LAST:event_idtransaksiActionPerformed

    private void tglpinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tglpinjamActionPerformed
       tglkembali.requestFocus();

    }//GEN-LAST:event_tglpinjamActionPerformed

    private void tglkembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tglkembaliActionPerformed
      catatan.requestFocus();

    }//GEN-LAST:event_tglkembaliActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
       if (idtransaksi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih ID Transaksi yang akan dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data pengembalian ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                String sql = "DELETE FROM pengembalian WHERE id_transaksi = ?";
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, idtransaksi.getText().trim());
                ps.execute();

                JOptionPane.showMessageDialog(null, "Hapus Data Berhasil!");
                loadData();
                kosong();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error Hapus: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
     if (idtransaksi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cari dan pilih ID Transaksi terlebih dahulu!");
            return;
        }

        try {
            String sql = "INSERT INTO pengembalian (id_transaksi, keterangan, status_pengembalian) VALUES (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, idtransaksi.getText().trim());
            ps.setString(2, catatan.getText()); 
            ps.setString(3, Statuspengembalian.getSelectedItem().toString());
            
            ps.executeUpdate();

            String sqlUpdatePinjam = "UPDATE peminjaman SET status = 'Dikembalikan' WHERE id_transaksi = ?";
            PreparedStatement ps2 = connection.prepareStatement(sqlUpdatePinjam);
            ps2.setString(1, idtransaksi.getText().trim());
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pengembalian Berhasil Disimpan!");
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal Simpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        dispose();
        MainForm.main(null);
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
     if (idtransaksi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data pengembalian dari tabel terlebih dahulu!");
            return;
        }

        try {
            String sqlUpdate = "UPDATE pengembalian SET keterangan = ?, status_pengembalian = ? WHERE id_transaksi = ?";
            PreparedStatement ps = connection.prepareStatement(sqlUpdate);
            ps.setString(1, catatan.getText());
            ps.setString(2, Statuspengembalian.getSelectedItem().toString());
            ps.setString(3, idtransaksi.getText().trim());

            int updated = ps.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(null, "Update Data Pengembalian Berhasil!");
                loadData();
                kosong();
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan di tabel pengembalian!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error Update: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void cari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cari1ActionPerformed
 if (idtransaksi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Transaksi terlebih dahulu!");
            return;
        }

        try {
            String sql = "SELECT p.nis, a.nama, b.judul, p.tgl_pinjam, p.tgl_kembali "
                       + "FROM peminjaman p "
                       + "JOIN anggota a ON p.nis = a.nis "
                       + "JOIN buku b ON p.kode_buku = b.kode_buku "
                       + "WHERE p.id_transaksi = ?";
                       
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, idtransaksi.getText().trim());
            ResultSet res = ps.executeQuery();

            if (res.next()) {
                idanggota.setText(res.getString("nis"));
                nama.setText(res.getString("nama"));
                judulbuku.setText(res.getString("judul"));
                tglpinjam.setText(res.getString("tgl_pinjam"));
                tglkembali.setText(res.getString("tgl_kembali"));
                
                idanggota.setEditable(false);
                nama.setEditable(false);
                judulbuku.setEditable(false);
                tglpinjam.setEditable(false);
                tglkembali.setEditable(false);
            } else {
                JOptionPane.showMessageDialog(this, "ID Transaksi Peminjaman tidak ditemukan!");
                kosongkanDetail();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error Cari Transaksi: " + e.getMessage());
        }
    }//GEN-LAST:event_cari1ActionPerformed

    private void catatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_catatanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_catatanActionPerformed

    private void transaksikembaliMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transaksikembaliMouseClicked
    int row = transaksikembali.getSelectedRow();
        if (row != -1) {
            String idTrans = transaksikembali.getValueAt(row, 1).toString();
            String ket = transaksikembali.getValueAt(row, 2) != null ? transaksikembali.getValueAt(row, 2).toString() : "";
            String status = transaksikembali.getValueAt(row, 3).toString();

            idtransaksi.setText(idTrans);
            catatan.setText(ket);
            Statuspengembalian.setSelectedItem(status);

            cari1ActionPerformed(null);
        }
    }//GEN-LAST:event_transaksikembaliMouseClicked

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TransaksiKembali().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Nama;
    private javax.swing.JComboBox<String> Statuspengembalian;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton cari1;
    private javax.swing.JTextField catatan;
    private javax.swing.JTextField idanggota;
    private javax.swing.JTextField idtransaksi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField judulbuku;
    private javax.swing.JTextField nama;
    private javax.swing.JTextField tglkembali;
    private javax.swing.JTextField tglpinjam;
    private javax.swing.JTable transaksikembali;
    // End of variables declaration//GEN-END:variables
}
