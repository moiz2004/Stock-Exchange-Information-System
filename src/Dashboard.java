
public class Dashboard extends javax.swing.JFrame {

 
    public Dashboard() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        IncomeStatement = new javax.swing.JButton();
        CashFlow = new javax.swing.JButton();
        newsbtn = new javax.swing.JButton();
        sentiment = new javax.swing.JButton();
        BalanceSheet = new javax.swing.JButton();
        logo = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        search = new javax.swing.JTextField();
        com_name = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        IncomeStatement.setBackground(new java.awt.Color(0, 0, 0));
        IncomeStatement.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        IncomeStatement.setForeground(new java.awt.Color(255, 255, 255));
        IncomeStatement.setText("Income Statement");
        IncomeStatement.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        IncomeStatement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IncomeStatementActionPerformed(evt);
            }
        });
        jPanel1.add(IncomeStatement, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 165, 32));

        CashFlow.setBackground(new java.awt.Color(0, 0, 0));
        CashFlow.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        CashFlow.setForeground(new java.awt.Color(255, 255, 255));
        CashFlow.setText("Cash Flow");
        CashFlow.setBorder(null);
        CashFlow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CashFlowActionPerformed(evt);
            }
        });
        jPanel1.add(CashFlow, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 165, 32));

        newsbtn.setBackground(new java.awt.Color(0, 0, 0));
        newsbtn.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        newsbtn.setForeground(new java.awt.Color(255, 255, 255));
        newsbtn.setText("News");
        newsbtn.setBorder(null);
        newsbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newsbtnActionPerformed(evt);
            }
        });
        jPanel1.add(newsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 165, 32));

        sentiment.setBackground(new java.awt.Color(0, 0, 0));
        sentiment.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        sentiment.setForeground(new java.awt.Color(255, 255, 255));
        sentiment.setText("Market Sentiment");
        sentiment.setBorder(null);
        jPanel1.add(sentiment, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 165, 32));

        BalanceSheet.setBackground(new java.awt.Color(0, 0, 0));
        BalanceSheet.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        BalanceSheet.setForeground(new java.awt.Color(255, 255, 255));
        BalanceSheet.setText("Balance Sheet");
        BalanceSheet.setBorder(null);
        BalanceSheet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BalanceSheetActionPerformed(evt);
            }
        });
        jPanel1.add(BalanceSheet, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 165, 32));

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jPanel1.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, 0, 290, 170));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("?");
        jButton1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 540, 30, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 740));

        jPanel3.setBackground(new java.awt.Color(0, 204, 102));
        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        search.setText("Searching...");
        search.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        com_name.setFont(new java.awt.Font("Serif", 3, 36)); // NOI18N
        com_name.setText("SXME.com");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(com_name, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 573, Short.MAX_VALUE)
                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(com_name, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(7, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 1070, 70));
        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 70, 1070, 510));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void newsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newsbtnActionPerformed
        NewsUI open = new NewsUI();
            open.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_newsbtnActionPerformed

    private void IncomeStatementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IncomeStatementActionPerformed
        IncomeUI open = new IncomeUI();
            open.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_IncomeStatementActionPerformed

    private void BalanceSheetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BalanceSheetActionPerformed
        BalanceSheetUI open = new BalanceSheetUI();
            open.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_BalanceSheetActionPerformed

    private void CashFlowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CashFlowActionPerformed
        CashFlowUI open = new CashFlowUI();
            open.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_CashFlowActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BalanceSheet;
    private javax.swing.JButton CashFlow;
    private javax.swing.JButton IncomeStatement;
    private javax.swing.JLabel com_name;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel logo;
    private javax.swing.JButton newsbtn;
    private javax.swing.JTextField search;
    private javax.swing.JButton sentiment;
    // End of variables declaration//GEN-END:variables
}
