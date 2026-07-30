/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author user40
 */
import DBConnection.DBConnectionProductM;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class salestable extends javax.swing.JFrame {

    /**
     * Creates new form salestable
     */
    public salestable() {
        initComponents();

        txtTransactionID.setEditable(false);
        txtDate.setEditable(false);
        txtProductCode.setEditable(false);
        txtTotal.setEditable(false);

        loadProducts();
        loadSales();
        prepareNewSale();
    }

    public void loadProducts() {

        cmbProductName.removeAllItems();

        try {

            Connection con = DBConnectionProductM.getConnection();

            String sql = "SELECT ProductName FROM products ORDER BY ProductName ASC";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                cmbProductName.addItem(
                        rs.getString("ProductName")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    public void loadSales() {

        DefaultTableModel model
                = (DefaultTableModel) tblSales.getModel();

        model.setRowCount(0);

        try {

            Connection con = DBConnectionProductM.getConnection();

            String sql
                    = "SELECT recordNo, transactionID, salesDate, "
                    + "productCode, productName, quantity, price, total "
                    + "FROM salestable "
                    + "ORDER BY recordNo ASC";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("recordNo"),
                    rs.getString("transactionID"),
                    rs.getString("salesDate"),
                    rs.getString("productCode"),
                    rs.getString("productName"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getDouble("total")
                });

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    public void prepareNewSale() {

        txtTransactionID.setText(generateTransactionID());

        txtDate.setText(
                LocalDate.now().toString()
        );

        txtProductCode.setText("");
        txtQuantity.setText("");
        txtTotal.setText("");

        if (cmbProductName.getItemCount() > 0) {
            cmbProductName.setSelectedIndex(0);
        }
    }

    public void calculateTotal() {

        if (cmbProductName.getSelectedItem() == null) {
            return;
        }

        if (txtQuantity.getText().trim().isEmpty()) {
            txtTotal.setText("");
            return;
        }

        try {

            int quantity
                    = Integer.parseInt(txtQuantity.getText().trim());

            String productName
                    = cmbProductName.getSelectedItem().toString();

            Connection con = DBConnectionProductM.getConnection();

            String sql = "SELECT Price FROM products "
                    + "WHERE ProductName = ?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, productName);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                double price = rs.getDouble("Price");

                double total = price * quantity;

                txtTotal.setText(
                        String.format("%.2f", total)
                );
            }

        } catch (NumberFormatException e) {

            txtTotal.setText("");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    private String generateTransactionID() {

        String newID = "T001";

        try {

            Connection con = DBConnectionProductM.getConnection();

            String sql = "SELECT transactionID FROM salestable ORDER BY recordNo DESC LIMIT 1";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                String lastID = rs.getString("transactionID");

                int number = Integer.parseInt(lastID.substring(1));

                newID = String.format("T%03d", number + 1);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }

        return newID;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        label1 = new java.awt.Label();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSales = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        label2 = new java.awt.Label();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnClearSearch = new javax.swing.JButton();
        label3 = new java.awt.Label();
        label4 = new java.awt.Label();
        label5 = new java.awt.Label();
        label6 = new java.awt.Label();
        label7 = new java.awt.Label();
        label8 = new java.awt.Label();
        txtTransactionID = new javax.swing.JTextField();
        txtDate = new javax.swing.JTextField();
        txtProductCode = new javax.swing.JTextField();
        txtQuantity = new javax.swing.JTextField();
        btnback = new javax.swing.JButton();
        txtTotal = new javax.swing.JTextField();
        btnproductmanage = new javax.swing.JButton();
        btnreport = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        cmbProductName = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jPanel4.setBackground(new java.awt.Color(102, 0, 0));

        label1.setAlignment(java.awt.Label.CENTER);
        label1.setFont(new java.awt.Font("Aharoni", 1, 48)); // NOI18N
        label1.setForeground(new java.awt.Color(255, 255, 255));
        label1.setText("CASHIER");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(805, 805, 805)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        tblSales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "RECORD NO.", "TRANSACTION ID", "DATE", "PRODUCT CODE", "PRODUCT NAME", "QUANTITY", "PRICE", "TOTAL"
            }
        ));
        tblSales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSalesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSales);
        if (tblSales.getColumnModel().getColumnCount() > 0) {
            tblSales.getColumnModel().getColumn(0).setMinWidth(110);
            tblSales.getColumnModel().getColumn(0).setMaxWidth(200);
        }

        jPanel3.setBackground(new java.awt.Color(102, 102, 102));

        jPanel5.setBackground(new java.awt.Color(0, 0, 0));

        label2.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label2.setForeground(new java.awt.Color(255, 255, 255));
        label2.setText("TRANSACTION ID:");

        btnSearch.setText("🔍");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnClearSearch.setText("CLEAR");
        btnClearSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearSearchActionPerformed(evt);
            }
        });

        label3.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label3.setForeground(new java.awt.Color(255, 255, 255));
        label3.setText("DATE:");

        label4.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label4.setForeground(new java.awt.Color(255, 255, 255));
        label4.setText("PRODUCT CODE:");

        label5.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label5.setForeground(new java.awt.Color(255, 255, 255));
        label5.setText("PRODUCT NAME:");

        label6.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label6.setForeground(new java.awt.Color(255, 255, 255));
        label6.setText("QUANTITY");

        label7.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label7.setForeground(new java.awt.Color(255, 255, 255));
        label7.setText("TOTAL:");

        label8.setFont(new java.awt.Font("Aharoni", 0, 18)); // NOI18N
        label8.setForeground(new java.awt.Color(255, 255, 255));
        label8.setText("SEARCH:");

        txtTransactionID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTransactionIDActionPerformed(evt);
            }
        });

        txtProductCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductCodeActionPerformed(evt);
            }
        });

        txtQuantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQuantityActionPerformed(evt);
            }
        });

        btnback.setBackground(new java.awt.Color(51, 51, 51));
        btnback.setFont(new java.awt.Font("Aharoni", 1, 24)); // NOI18N
        btnback.setForeground(new java.awt.Color(255, 255, 255));
        btnback.setText("BACK");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });

        btnproductmanage.setBackground(new java.awt.Color(51, 51, 51));
        btnproductmanage.setFont(new java.awt.Font("Aharoni", 1, 16)); // NOI18N
        btnproductmanage.setForeground(new java.awt.Color(255, 255, 255));
        btnproductmanage.setText("PRODUCT MANAGEMENT");
        btnproductmanage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnproductmanageActionPerformed(evt);
            }
        });

        btnreport.setBackground(new java.awt.Color(51, 51, 51));
        btnreport.setFont(new java.awt.Font("Aharoni", 1, 18)); // NOI18N
        btnreport.setForeground(new java.awt.Color(255, 255, 255));
        btnreport.setText("REPORT");
        btnreport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnreportActionPerformed(evt);
            }
        });

        jPanel6.setBackground(new java.awt.Color(102, 102, 102));

        jButton6.setBackground(new java.awt.Color(51, 51, 51));
        jButton6.setFont(new java.awt.Font("Aharoni", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("ADD");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(51, 51, 51));
        jButton7.setFont(new java.awt.Font("Aharoni", 1, 15)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("UPDATE");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(51, 51, 51));
        jButton8.setFont(new java.awt.Font("Aharoni", 1, 16)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("DELETE");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(51, 51, 51));
        jButton9.setFont(new java.awt.Font("Aharoni", 1, 18)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("CLEAR");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton10.setBackground(new java.awt.Color(51, 51, 51));
        jButton10.setFont(new java.awt.Font("Aharoni", 1, 15)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("REFRESH");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        cmbProductName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbProductNameActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 516, Short.MAX_VALUE)
                    .addComponent(btnback, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(label8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClearSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbProductName, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtQuantity))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTotal))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDate))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTransactionID, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 53, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btnproductmanage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnreport, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnClearSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(label8, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTransactionID, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(label5, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(cmbProductName))
                .addGap(33, 33, 33)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label7, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(116, 116, 116)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnproductmanage, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnreport, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnback, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addContainerGap(126, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtProductCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductCodeActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        // TODO add your handling code here:
        vinluanMain vm = new vinluanMain();
        vm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnproductmanageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnproductmanageActionPerformed
        // TODO add your handling code here:
        productmanage pm = new productmanage();
        pm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnproductmanageActionPerformed

    private void btnreportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnreportActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnreportActionPerformed

    private void cmbProductNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProductNameActionPerformed
        // TODO add your handling code here:
        if (cmbProductName.getSelectedItem() == null) {
            return;
        }

        String productName
                = cmbProductName.getSelectedItem().toString();

        try {

            Connection con = DBConnectionProductM.getConnection();

            String sql = "SELECT ProductCode, Price "
                    + "FROM products "
                    + "WHERE ProductName = ?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, productName);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                txtProductCode.setText(
                        rs.getString("ProductCode")
                );

                calculateTotal();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }//GEN-LAST:event_cmbProductNameActionPerformed

    private void txtTransactionIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTransactionIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTransactionIDActionPerformed

    private void txtQuantityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQuantityActionPerformed
        // TODO add your handling code here:
        calculateTotal();
    }//GEN-LAST:event_txtQuantityActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        if (txtTransactionID.getText().trim().isEmpty()
                || txtDate.getText().trim().isEmpty()
                || txtProductCode.getText().trim().isEmpty()
                || cmbProductName.getSelectedItem() == null
                || txtQuantity.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all fields before adding a sale."
            );

            return;
        }

        int quantity;

        try {

            quantity = Integer.parseInt(
                    txtQuantity.getText().trim()
            );

            if (quantity <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Quantity must be greater than 0."
                );

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid quantity."
            );

            return;
        }

        Connection con = null;

        try {

            con = DBConnectionProductM.getConnection();

            con.setAutoCommit(false);

            String productCode
                    = txtProductCode.getText().trim();

            String productName
                    = cmbProductName.getSelectedItem().toString();

            // Get product price and stock
            String checkProduct
                    = "SELECT Price, Quantity FROM products "
                    + "WHERE ProductCode = ?";

            PreparedStatement productPst
                    = con.prepareStatement(checkProduct);

            productPst.setString(1, productCode);

            ResultSet rs = productPst.executeQuery();

            if (!rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product not found."
                );

                con.rollback();
                return;
            }

            double price = rs.getDouble("Price");
            int stock = rs.getInt("Quantity");

            if (quantity > stock) {

                JOptionPane.showMessageDialog(
                        this,
                        "Not enough stock.\nAvailable stock: "
                        + stock
                );

                con.rollback();
                return;
            }

            double total = price * quantity;

            // Insert sale
            String insertSale
                    = "INSERT INTO salestable "
                    + "(transactionID, salesDate, productCode, "
                    + "productName, quantity, price, total) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement salePst
                    = con.prepareStatement(insertSale);

            salePst.setString(
                    1,
                    txtTransactionID.getText().trim()
            );

            salePst.setString(
                    2,
                    txtDate.getText().trim()
            );

            salePst.setString(
                    3,
                    productCode
            );

            salePst.setString(
                    4,
                    productName
            );

            salePst.setInt(
                    5,
                    quantity
            );

            salePst.setDouble(
                    6,
                    price
            );

            salePst.setDouble(
                    7,
                    total
            );

            salePst.executeUpdate();

            // Reduce product stock
            String updateStock
                    = "UPDATE products "
                    + "SET Quantity = Quantity - ? "
                    + "WHERE ProductCode = ?";

            PreparedStatement stockPst
                    = con.prepareStatement(updateStock);

            stockPst.setInt(1, quantity);
            stockPst.setString(2, productCode);

            stockPst.executeUpdate();

            con.commit();

            txtTotal.setText(
                    String.format("%.2f", total)
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Sale added successfully!"
            );

            loadSales();
            prepareNewSale();

        } catch (HeadlessException | SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex);
            }

            JOptionPane.showMessageDialog(this, e);

        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        if (txtTransactionID.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a sale to update."
            );

            return;
        }

        if (cmbProductName.getSelectedItem() == null
                || txtQuantity.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all fields."
            );

            return;
        }

        int newQuantity;

        try {

            newQuantity = Integer.parseInt(
                    txtQuantity.getText().trim()
            );

            if (newQuantity <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Quantity must be greater than 0."
                );
                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid quantity."
            );

            return;
        }

        Connection con = null;

        try {

            con = DBConnectionProductM.getConnection();

            con.setAutoCommit(false);

            // Find the original sale
            String oldSale
                    = "SELECT productCode, quantity "
                    + "FROM salestable "
                    + "WHERE transactionID = ?";

            PreparedStatement oldPst
                    = con.prepareStatement(oldSale);

            oldPst.setString(
                    1,
                    txtTransactionID.getText().trim()
            );

            ResultSet oldRs = oldPst.executeQuery();

            if (!oldRs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Sale not found."
                );

                con.rollback();
                return;
            }

            String oldProductCode
                    = oldRs.getString("productCode");

            int oldQuantity
                    = oldRs.getInt("quantity");

            String newProductCode
                    = txtProductCode.getText().trim();

            String productName
                    = cmbProductName.getSelectedItem().toString();

            // Restore the old stock first
            String restoreStock
                    = "UPDATE products "
                    + "SET Quantity = Quantity + ? "
                    + "WHERE ProductCode = ?";

            PreparedStatement restorePst
                    = con.prepareStatement(restoreStock);

            restorePst.setInt(1, oldQuantity);
            restorePst.setString(2, oldProductCode);

            restorePst.executeUpdate();

            // Get new product price and stock
            String productSql
                    = "SELECT Price, Quantity "
                    + "FROM products "
                    + "WHERE ProductCode = ?";

            PreparedStatement productPst
                    = con.prepareStatement(productSql);

            productPst.setString(1, newProductCode);

            ResultSet productRs
                    = productPst.executeQuery();

            if (!productRs.next()) {

                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Product not found."
                );

                return;
            }

            double price
                    = productRs.getDouble("Price");

            int availableStock
                    = productRs.getInt("Quantity");

            if (newQuantity > availableStock) {

                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Not enough stock.\nAvailable stock: "
                        + availableStock
                );

                return;
            }

            double total = price * newQuantity;

            // Deduct new stock
            String deductStock
                    = "UPDATE products "
                    + "SET Quantity = Quantity - ? "
                    + "WHERE ProductCode = ?";

            PreparedStatement deductPst
                    = con.prepareStatement(deductStock);

            deductPst.setInt(1, newQuantity);
            deductPst.setString(2, newProductCode);

            deductPst.executeUpdate();

            // Update sale
            String updateSale
                    = "UPDATE salestable SET "
                    + "salesDate=?, "
                    + "productCode=?, "
                    + "productName=?, "
                    + "quantity=?, "
                    + "price=?, "
                    + "total=? "
                    + "WHERE transactionID=?";

            PreparedStatement updatePst
                    = con.prepareStatement(updateSale);

            updatePst.setString(
                    1,
                    txtDate.getText().trim()
            );

            updatePst.setString(
                    2,
                    newProductCode
            );

            updatePst.setString(
                    3,
                    productName
            );

            updatePst.setInt(
                    4,
                    newQuantity
            );

            updatePst.setDouble(
                    5,
                    price
            );

            updatePst.setDouble(
                    6,
                    total
            );

            updatePst.setString(
                    7,
                    txtTransactionID.getText().trim()
            );

            updatePst.executeUpdate();

            con.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Sale updated successfully!"
            );

            loadSales();
            prepareNewSale();

        } catch (HeadlessException | SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex);
            }

            JOptionPane.showMessageDialog(this, e);
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        if (txtTransactionID.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a sale to delete."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this sale?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = null;

        try {

            con = DBConnectionProductM.getConnection();

            con.setAutoCommit(false);

            // Get original product and quantity
            String findSale
                    = "SELECT productCode, quantity "
                    + "FROM salestable "
                    + "WHERE transactionID=?";

            PreparedStatement findPst
                    = con.prepareStatement(findSale);

            findPst.setString(
                    1,
                    txtTransactionID.getText().trim()
            );

            ResultSet rs = findPst.executeQuery();

            if (!rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Sale not found."
                );

                con.rollback();
                return;
            }

            String productCode
                    = rs.getString("productCode");

            int quantity
                    = rs.getInt("quantity");

            // Return stock
            String restore
                    = "UPDATE products "
                    + "SET Quantity = Quantity + ? "
                    + "WHERE ProductCode = ?";

            PreparedStatement restorePst
                    = con.prepareStatement(restore);

            restorePst.setInt(1, quantity);
            restorePst.setString(2, productCode);

            restorePst.executeUpdate();

            // Delete sale
            String delete
                    = "DELETE FROM salestable "
                    + "WHERE transactionID=?";

            PreparedStatement deletePst
                    = con.prepareStatement(delete);

            deletePst.setString(
                    1,
                    txtTransactionID.getText().trim()
            );

            deletePst.executeUpdate();

            con.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Sale deleted successfully!"
            );

            loadSales();
            prepareNewSale();

        } catch (HeadlessException | SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex);
            }

            JOptionPane.showMessageDialog(this, e);
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        prepareNewSale();

        txtSearch.setText("");

        tblSales.clearSelection();
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        loadProducts();
        loadSales();

        JOptionPane.showMessageDialog(
                this,
                "Sales list refreshed."
        );
    }//GEN-LAST:event_jButton10ActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String search
                = txtSearch.getText().trim();

        if (search.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a Transaction ID, Product Code, Product Name, or Date."
            );

            return;
        }

        DefaultTableModel model
                = (DefaultTableModel) tblSales.getModel();

        model.setRowCount(0);

        try {

            Connection con
                    = DBConnectionProductM.getConnection();

            String sql
                    = "SELECT recordNo, transactionID, salesDate, "
                    + "productCode, productName, quantity, price, total "
                    + "FROM salestable "
                    + "WHERE transactionID LIKE ? "
                    + "OR productCode LIKE ? "
                    + "OR productName LIKE ? "
                    + "OR salesDate LIKE ? "
                    + "ORDER BY recordNo ASC";

            PreparedStatement pst
                    = con.prepareStatement(sql);

            String value = "%" + search + "%";

            pst.setString(1, value);
            pst.setString(2, value);
            pst.setString(3, value);
            pst.setString(4, value);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("recordNo"),
                    rs.getString("transactionID"),
                    rs.getString("salesDate"),
                    rs.getString("productCode"),
                    rs.getString("productName"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getDouble("total")
                });
            }

            if (model.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "No sales record found."
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnClearSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearSearchActionPerformed
        // TODO add your handling code here:
        txtSearch.setText("");

        loadSales();
    }//GEN-LAST:event_btnClearSearchActionPerformed

    private void tblSalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSalesMouseClicked
        // TODO add your handling code here:
        int row = tblSales.getSelectedRow();

        if (row == -1) {
            return;
        }

        // Record No. - column 0
        Object transactionID = tblSales.getValueAt(row, 1);
        Object salesDate = tblSales.getValueAt(row, 2);
        Object productCode = tblSales.getValueAt(row, 3);
        Object productName = tblSales.getValueAt(row, 4);
        Object quantity = tblSales.getValueAt(row, 5);
        Object total = tblSales.getValueAt(row, 6);

        // Transaction ID
        txtTransactionID.setText(
                transactionID == null ? "" : transactionID.toString()
        );

        // Date
        txtDate.setText(
                salesDate == null ? "" : salesDate.toString()
        );

        // Product Code
        txtProductCode.setText(
                productCode == null ? "" : productCode.toString()
        );

        // Product Name
        if (productName != null) {
            cmbProductName.setSelectedItem(productName.toString());
        } else {
            cmbProductName.setSelectedIndex(-1);
        }

        // Quantity
        txtQuantity.setText(
                quantity == null ? "" : quantity.toString()
        );

        // Total
        txtTotal.setText(
                total == null ? "" : total.toString()
        );
    }//GEN-LAST:event_tblSalesMouseClicked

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(salestable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(salestable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(salestable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(salestable.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new salestable().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClearSearch;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnproductmanage;
    private javax.swing.JButton btnreport;
    private javax.swing.JComboBox<String> cmbProductName;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private java.awt.Label label1;
    private java.awt.Label label2;
    private java.awt.Label label3;
    private java.awt.Label label4;
    private java.awt.Label label5;
    private java.awt.Label label6;
    private java.awt.Label label7;
    private java.awt.Label label8;
    private javax.swing.JTable tblSales;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtProductCode;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JTextField txtTransactionID;
    // End of variables declaration//GEN-END:variables

}
