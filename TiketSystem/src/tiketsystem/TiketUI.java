/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tiketsystem;

/**
 *
 * @author Guntur
 */
public class TiketUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TiketUI.class.getName());

    /**
     * Creates new form TiketUI
     */
public TiketUI(boolean showHistory) {
    initComponents();
    setLocationRelativeTo(null);

    listModel = new javax.swing.DefaultListModel<>();
    jList1.setModel(listModel);

    if (showHistory) {
        loadHistoryOnly();

        // Disable features in history mode
        jToggleButton1.setEnabled(false); // Cari Tiket
        jToggleButton2.setEnabled(false); // Reset
        jComboBox1.setEnabled(false);
        jComboBox2.setEnabled(false);

    } else {
        loadData();
        setupListClick();
        jToggleButton2.addActionListener(evt -> resetTiketAction());
    }
    
    jLabel4.setText(
    "<html><table width='520'><tr>"
    + "<td width='150'><b>Airline</b></td>"
    + "<td width='100'><b>Asal</b></td>"
    + "<td width='30'></td>"
    + "<td width='100'><b>Tujuan</b></td>"
    + "<td width='120' align='right'><b>Harga</b></td>"
    + "</tr></table></html>"
);
    
    jToggleButton3.setText("Kembali");
    jToggleButton3.addActionListener(this::jToggleButton3ActionPerformed);
}

private void loadHistoryOnly() {

    listModel.clear();

    for (PurchaseSystem p : PurchaseSystem.getAll()) {

        TiketSystem tiket = TiketSystem.getById(p.getTicketId());

        if (tiket != null) {

            String historyText =
                    "Nama: " + p.getBuyerName()
                    + " | Email: " + p.getBuyerEmail()
                    + " | Airline: " + tiket.getAirline()
                    + " | " + tiket.getOrigin()
                    + " -> " + tiket.getDestination()
                    + " | Rp " + tiket.getPrice();

            listModel.addElement(
                    new TiketSystem(historyText, "", "", 0)
            );
        }
    }
}

private void openHistoryPage() {

    javax.swing.JFrame historyFrame = new javax.swing.JFrame("History Tiket");
    historyFrame.setSize(500, 400);
    historyFrame.setLocationRelativeTo(null);

    javax.swing.DefaultListModel<String> historyModel = new javax.swing.DefaultListModel<>();
    javax.swing.JList<String> historyList = new javax.swing.JList<>(historyModel);

    // Ambil semua pembelian
    for (PurchaseSystem p : PurchaseSystem.getAll()) {

        // Ambil detail tiket berdasarkan tiket_id
        TiketSystem tiket = TiketSystem.getById(p.getTicketId());

        if (tiket != null) {
            String data = "Nama: " + p.getBuyerName()
                    + " | Email: " + p.getBuyerEmail()
                    + " | Airline: " + tiket.getAirline()
                    + " | " + tiket.getOrigin() + " -> " + tiket.getDestination()
                    + " | Rp " + tiket.getPrice();

            historyModel.addElement(data);
        }
    }

    javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(historyList);
    historyFrame.add(scrollPane);

    historyFrame.setVisible(true);
}


private void resetTiketAction() {
    // Clear the database
    TiketSystem.deleteAll();
    
    // Clear the JList
    listModel.clear();
    
    // Optional confirmation
    javax.swing.JOptionPane.showMessageDialog(this, "Semua tiket berhasil di-reset!");
}

private javax.swing.DefaultListModel<TiketSystem> listModel;

private void loadData() {
    listModel.clear();
    for (TiketSystem t : TiketSystem.getAll()) {
        listModel.addElement(t);
    }
    
}

private void setupListClick() {
    jList1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            if (evt.getClickCount() == 2) { // double-click to open detail
                int index = jList1.locationToIndex(evt.getPoint());
                if (index >= 0) {
                    TiketSystem selectedTiket = listModel.getElementAt(index);
                    openTiketDetailPage(selectedTiket);
                }
            }
        }
    });
}

private void openTiketDetailPage(TiketSystem tiket) {
    javax.swing.JFrame detailFrame = new javax.swing.JFrame("Detail Tiket");
    detailFrame.setSize(400, 300);
    detailFrame.setLocationRelativeTo(null);

    javax.swing.JLabel lblAirline = new javax.swing.JLabel("Airline: " + tiket.getAirline());
    javax.swing.JLabel lblOrigin = new javax.swing.JLabel("Origin: " + tiket.getOrigin());
    javax.swing.JLabel lblDestination = new javax.swing.JLabel("Destination: " + tiket.getDestination());
    javax.swing.JLabel lblPrice = new javax.swing.JLabel("Price: Rp " + tiket.getPrice());

    javax.swing.JLabel lblName = new javax.swing.JLabel("Your Name:");
    javax.swing.JTextField txtName = new javax.swing.JTextField();

    javax.swing.JLabel lblEmail = new javax.swing.JLabel("Your Email:");
    javax.swing.JTextField txtEmail = new javax.swing.JTextField();

    javax.swing.JButton btnBuy = new javax.swing.JButton("Buy Ticket");

    btnBuy.addActionListener(e -> {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();

        if (name.isEmpty() || email.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(detailFrame, "Please enter your name and email!");
            return;
        }

        PurchaseSystem purchase = new PurchaseSystem(name, email, tiket.getId());
        purchase.insert();
        detailFrame.dispose(); // close the detail page after purchase
    });

    javax.swing.JPanel panel = new javax.swing.JPanel();
    panel.setLayout(new java.awt.GridLayout(7, 2, 5, 5)); // 7 rows, 2 columns

    panel.add(lblAirline);
    panel.add(new javax.swing.JLabel()); // empty
    panel.add(lblOrigin);
    panel.add(new javax.swing.JLabel());
    panel.add(lblDestination);
    panel.add(new javax.swing.JLabel());
    panel.add(lblPrice);
    panel.add(new javax.swing.JLabel());
    panel.add(lblName);
    panel.add(txtName);
    panel.add(lblEmail);
    panel.add(txtEmail);
    panel.add(new javax.swing.JLabel());
    panel.add(btnBuy);

    detailFrame.add(panel);
    detailFrame.setVisible(true);
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jToggleButton1 = new javax.swing.JToggleButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jLabel4 = new javax.swing.JLabel();
        jToggleButton2 = new javax.swing.JToggleButton();
        jToggleButton3 = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Tiket System");

        jLabel2.setText("Masukan Tempat Asal");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Jakarta", "Depok", "Bogor", "Bekasi", "Tangerang" }));

        jLabel3.setText("Masukan Tempat Tujuan");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Jakarta", "Depok", "Bogor", "Bekasi", "Tangerang" }));

        jToggleButton1.setText("Cari Tiket");
        jToggleButton1.addActionListener(this::jToggleButton1ActionPerformed);

        jScrollPane1.setViewportView(jList1);

        jLabel4.setText("Ini Tiket Yang Tersedia");

        jToggleButton2.setText("Reset Tiket");

        jToggleButton3.setText("Kembali");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(227, 227, 227))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jToggleButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jToggleButton1)
                                .addGap(64, 64, 64)
                                .addComponent(jToggleButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(21, 21, 21))))))
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 504, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jToggleButton1)
                    .addComponent(jToggleButton2)
                    .addComponent(jToggleButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        // TODO add your handling code here:
         String asal = jComboBox1.getSelectedItem().toString();
    String tujuan = jComboBox2.getSelectedItem().toString();

    if (asal.equals(tujuan)) {
        listModel.clear();
        listModel.addElement(
                new TiketSystem("Error: Asal & Tujuan Tidak Boleh Sama",
                        asal, tujuan, 0)
        );
        return;
    }


    // Reload (optional but safe)
    loadData();
     listModel.clear();

    for (TiketSystem t : TiketSystem.getAll()) {

        if (t.getOrigin().equalsIgnoreCase(asal)
                && t.getDestination().equalsIgnoreCase(tujuan)) {

            listModel.addElement(t);
        }
    }
    
    }//GEN-LAST:event_jToggleButton1ActionPerformed
private void jToggleButton3ActionPerformed(java.awt.event.ActionEvent evt) {
    FirstTiketUI firstUI = new FirstTiketUI();
    firstUI.setVisible(true);
    
    // Optional: close current window
    this.dispose();
}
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
        java.awt.EventQueue.invokeLater(() -> new TiketUI(false).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    public static transient volatile javax.swing.JList<TiketSystem> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton3;
    // End of variables declaration//GEN-END:variables
}
