import javax.swing.*;
import java.awt.*;

public class interfaceSleep extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(interfaceSleep.class.getName());

    public interfaceSleep() {
        
        initComponents();
    }

    @SuppressWarnings("unchecked")

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        btn_initiategame = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel2.setText("Sleep Game");

        btn_initiategame.setText("Iniciar");
        btn_initiategame.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_initiategameActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(245, 245, 245)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(331, 331, 331)
                        .addComponent(btn_initiategame)))
                .addContainerGap(294, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(131, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(72, 72, 72)
                .addComponent(btn_initiategame)
                .addGap(190, 190, 190))
        );

        setSize(new java.awt.Dimension(806, 492));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_initiategameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_initiategameActionPerformed
        interfacetrueSleep sleep = new interfacetrueSleep();
        setVisible(false);
        sleep.setVisible(true);
            
        
    }//GEN-LAST:event_btn_initiategameActionPerformed

    public static void main(String args[]) {
        interfaceSleep menu = new interfaceSleep();
        menu.setVisible(false);
        
        java.awt.EventQueue.invokeLater(() -> new interfaceSleep().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_initiategame;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
