
public class interfacetrueSleep extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(interfacetrueSleep.class.getName());
    ;
    

    public interfacetrueSleep() {
        initComponents();
        btncontinuetxt.setVisible(false);
        btnconfirm2.setVisible(false);
        txt2.setVisible(false);
        txtVessel.setVisible(false);
        txtAnother.setVisible(false);
        txtAnotherband.setVisible(false);
        txtSleepToken.setVisible(false);
        nomeBand.setVisible(false);
        txt3.setVisible(false);
        txt30.setVisible(false);
        btnjogar.setVisible(false);
        btncontinuetxt2.setVisible(false);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        txt1 = new javax.swing.JLabel();
        nameEntity = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        nomeJog = new javax.swing.JTextField();
        btnconfirm1 = new javax.swing.JButton();
        txtVessel = new javax.swing.JLabel();
        txtAnother = new javax.swing.JLabel();
        btncontinuetxt = new javax.swing.JButton();
        nomeBand = new javax.swing.JTextField();
        btnconfirm2 = new javax.swing.JButton();
        txt2 = new javax.swing.JLabel();
        txtSleepToken = new javax.swing.JLabel();
        txtAnotherband = new javax.swing.JLabel();
        btnjogar = new javax.swing.JButton();
        txt3 = new javax.swing.JLabel();
        btncontinuetxt2 = new javax.swing.JButton();
        txt30 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txt1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txt1.setText("Olá, eu sou Sleep, qual é o seu nome?");

        nameEntity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        nameEntity.setText("Sleep");

        nomeJog.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nomeJog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomeJogActionPerformed(evt);
            }
        });

        btnconfirm1.setText("Confirmar");
        btnconfirm1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnconfirm1ActionPerformed(evt);
            }
        });

        txtVessel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtVessel.setText("Então você é o Vessel...");

        txtAnother.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtAnother.setText("Ah, bem, eu te chamarei de Vessel de qualquer forma");

        btncontinuetxt.setText("Continuar");
        btncontinuetxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncontinuetxtActionPerformed(evt);
            }
        });

        nomeBand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomeBandActionPerformed(evt);
            }
        });

        btnconfirm2.setText("Confirmar");
        btnconfirm2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnconfirm2ActionPerformed(evt);
            }
        });

        txt2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txt2.setText("Qual o nome da banda que você vai querer ter?");

        txtSleepToken.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtSleepToken.setText("Boa escolha de nome!");

        txtAnotherband.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtAnotherband.setText("Bem, o nome vai ser Sleep Token mesmo...");

        btnjogar.setText("Jogar");
        btnjogar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnjogarActionPerformed(evt);
            }
        });

        txt3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txt3.setText("Bem, seu objetivo é simples, faça shows e ganhe pontos para comprar mais integrantes");

        btncontinuetxt2.setText("Continuar");
        btncontinuetxt2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncontinuetxt2ActionPerformed(evt);
            }
        });

        txt30.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txt30.setText("para sua banda e objetos para os deixar mais \"fortes\". Boa sorte!");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(nameEntity))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt30)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txt3)
                                .addGap(33, 33, 33)
                                .addComponent(txtAnotherband)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtSleepToken)
                                .addGap(36, 36, 36)
                                .addComponent(txt2)
                                .addGap(18, 18, 18)
                                .addComponent(txtAnother)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtVessel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt1, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnconfirm2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btncontinuetxt2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnjogar)
                        .addGap(12, 12, 12))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nomeBand, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nomeJog, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btncontinuetxt)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnconfirm1)))
                .addGap(907, 907, 907))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(442, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(nameEntity)
                        .addGap(135, 135, 135))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txt3)
                                    .addComponent(txtAnotherband, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtSleepToken)
                                    .addComponent(txt2)
                                    .addComponent(txtAnother)
                                    .addComponent(txt1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtVessel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt30))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(71, 71, 71)))
                        .addGap(61, 61, 61))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nomeBand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nomeJog, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnconfirm1)
                            .addComponent(btncontinuetxt)
                            .addComponent(btnconfirm2)
                            .addComponent(btnjogar)
                            .addComponent(btncontinuetxt2))
                        .addGap(73, 73, 73))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nomeJogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomeJogActionPerformed
       
    }//GEN-LAST:event_nomeJogActionPerformed

    private void btnconfirm1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnconfirm1ActionPerformed
      String resposta = nomeJog.getText().trim();
      
      if (resposta.equalsIgnoreCase("Vessel")) {
          txtVessel.setVisible(true);
          txt1.setVisible(false);
          nomeJog.setVisible(false);
          btnconfirm1.setVisible(false);
          btncontinuetxt.setVisible(true);
      }else {
          txtAnother.setVisible(true);
          txt1.setVisible(false);
          nomeJog.setVisible(false);
          btnconfirm1.setVisible(false);
          btncontinuetxt.setVisible(true);   
      } 
      
    }//GEN-LAST:event_btnconfirm1ActionPerformed

    private void nomeBandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomeBandActionPerformed
        
    }//GEN-LAST:event_nomeBandActionPerformed

    private void btncontinuetxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncontinuetxtActionPerformed
        btncontinuetxt.setVisible(false);
        txt2.setVisible(true);
        txtVessel.setVisible(false);
        txtAnother.setVisible(false);
        btnconfirm2.setVisible(true);
        nomeBand.setVisible(true);
    }//GEN-LAST:event_btncontinuetxtActionPerformed

    private void btnconfirm2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnconfirm2ActionPerformed
        String resposta2 = nomeBand.getText().trim();
        
        if (resposta2.equalsIgnoreCase("Sleep Token")){
            txtSleepToken.setVisible(true);
            btnconfirm2.setVisible(false);
            nomeBand.setVisible(false);
            txt2.setVisible(false);
            btncontinuetxt2.setVisible(true);
        } else{
            nomeBand.setVisible(false);
            txtAnotherband.setVisible(true);
            btnconfirm2.setVisible(false);
            txt2.setVisible(false); 
            btncontinuetxt2.setVisible(true);
        }
    }//GEN-LAST:event_btnconfirm2ActionPerformed

    private void btncontinuetxt2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncontinuetxt2ActionPerformed
        btncontinuetxt2.setVisible(false);
        txtSleepToken.setVisible(false);
        txtAnotherband.setVisible(false);
        txt2.setVisible(false); 
        txt3.setVisible(true);
        txt30.setVisible(true);
        btnjogar.setVisible(true);
    }//GEN-LAST:event_btncontinuetxt2ActionPerformed

    private void btnjogarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnjogarActionPerformed
        sleepGametrue tela = new sleepGametrue();
        tela.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnjogarActionPerformed

    public static void main(String args[]) {
        //sleepGametrue jagunco = new sleepGametrue();
        
        java.awt.EventQueue.invokeLater(() -> new interfacetrueSleep().setVisible(false));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnconfirm1;
    private javax.swing.JButton btnconfirm2;
    private javax.swing.JButton btncontinuetxt;
    private javax.swing.JButton btncontinuetxt2;
    private javax.swing.JButton btnjogar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JLabel nameEntity;
    private javax.swing.JTextField nomeBand;
    private javax.swing.JTextField nomeJog;
    private javax.swing.JLabel txt1;
    private javax.swing.JLabel txt2;
    private javax.swing.JLabel txt3;
    private javax.swing.JLabel txt30;
    private javax.swing.JLabel txtAnother;
    private javax.swing.JLabel txtAnotherband;
    private javax.swing.JLabel txtSleepToken;
    private javax.swing.JLabel txtVessel;
    // End of variables declaration//GEN-END:variables

//    private static class nomeField {
//
//        public nomeField() {
//        }
//    }

    
}
