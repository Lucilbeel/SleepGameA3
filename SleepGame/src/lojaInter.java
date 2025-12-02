import sleepgame.bancodedados;
import sleepgame.loja;
import sleepgame.vessel;
import sleepgame.persoII;
import sleepgame.persoIII;
import sleepgame.persoIvy;


import javax.swing.JOptionPane;

public class lojaInter extends javax.swing.JFrame {
    //loja Loja = new loja();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(lojaInter.class.getName());
    private int pontos = bancodedados.lerPontos();
    private loja loja = new loja();
   
    public lojaInter() {
        initComponents();
        esperaPerso.setText("Espera: " + loja.precoEsperas);
        ivyperso.setText("Ivy: " + loja.precoIvys);
        IIIperso.setText("III: " + loja.precoIIIs);
        IIperso.setText("II: " + loja.precoIIs);
        txtPontosinL.setText("Pontos: " + pontos);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnII = new javax.swing.JButton();
        btnIII = new javax.swing.JButton();
        btnIvy = new javax.swing.JButton();
        IIperso = new javax.swing.JLabel();
        IIIperso = new javax.swing.JLabel();
        ivyperso = new javax.swing.JLabel();
        txtPontosinL = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();
        esperaPerso = new javax.swing.JLabel();
        btncomprarEsp = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnII.setText("Comprar");
        btnII.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIIActionPerformed(evt);
            }
        });

        btnIII.setText("Comprar");
        btnIII.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIIIActionPerformed(evt);
            }
        });

        btnIvy.setText("Comprar");
        btnIvy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIvyActionPerformed(evt);
            }
        });

        IIperso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        IIperso.setText("II: " + loja.precoIIs);

        IIIperso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        IIIperso.setText("III: " + loja.precoIIIs);

        ivyperso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        ivyperso.setText("Ivy: " + loja.precoIvys);

        txtPontosinL.setText("Pontos: " + this.pontos);

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        esperaPerso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        esperaPerso.setText("Espera: " + loja.precoEsperas);

        btncomprarEsp.setText("Comprar");
        btncomprarEsp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncomprarEspActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnVoltar)
                            .addComponent(txtPontosinL)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(esperaPerso)
                            .addComponent(IIperso)
                            .addComponent(IIIperso)
                            .addComponent(ivyperso))
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnIII)
                            .addComponent(btnIvy)
                            .addComponent(btnII)
                            .addComponent(btncomprarEsp))))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(txtPontosinL)
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(IIperso)
                                .addGap(49, 49, 49))
                            .addComponent(IIIperso))
                        .addGap(18, 18, 18)
                        .addComponent(ivyperso)
                        .addGap(18, 18, 18)
                        .addComponent(esperaPerso))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnII)
                        .addGap(22, 22, 22)
                        .addComponent(btnIII)
                        .addGap(18, 18, 18)
                        .addComponent(btnIvy)
                        .addGap(18, 18, 18)
                        .addComponent(btncomprarEsp)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(btnVoltar)
                .addGap(27, 27, 27))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        sleepGametrue principal = new sleepGametrue();
        lojaInter joja = new lojaInter();
        joja.setVisible(false);
        principal.setVisible(true);
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void comprarPersonagem(String nome) {
    String listaDesbloqueados = bancodedados.lerDesbloqueados();
    
    if (listaDesbloqueados.contains(nome)) {
        javax.swing.JOptionPane.showMessageDialog(this, nome + " já foi desbloqueado! Equipando...");
        bancodedados.salvarPersonagem(nome);
        return; 
    }
    int preco = loja.getPreco(nome);
    if (pontos >= preco) { 
        pontos -= preco;
        bancodedados.salvarPontos(pontos);      
        bancodedados.adicionarDesbloqueado(nome); 
        bancodedados.salvarPersonagem(nome);
        txtPontosinL.setText("Pontos: " + pontos);
        javax.swing.JOptionPane.showMessageDialog(this, nome + " comprado com sucesso!");
        
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Pontos insuficientes para comprar " + nome + ".");
    }

}


    private void btnIIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIIActionPerformed
        comprarPersonagem("II");
    }//GEN-LAST:event_btnIIActionPerformed

    private void btnIIIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIIIActionPerformed
        comprarPersonagem("III");
    }//GEN-LAST:event_btnIIIActionPerformed

    private void btnIvyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIvyActionPerformed
        comprarPersonagem("Ivy");
    }//GEN-LAST:event_btnIvyActionPerformed

    private void btncomprarEspActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncomprarEspActionPerformed
        comprarPersonagem("Espera");
    }//GEN-LAST:event_btncomprarEspActionPerformed
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new lojaInter().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel IIIperso;
    private javax.swing.JLabel IIperso;
    private javax.swing.JButton btnII;
    private javax.swing.JButton btnIII;
    private javax.swing.JButton btnIvy;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JButton btncomprarEsp;
    private javax.swing.JLabel esperaPerso;
    private javax.swing.JLabel ivyperso;
    private javax.swing.JLabel txtPontosinL;
    // End of variables declaration//GEN-END:variables
}
