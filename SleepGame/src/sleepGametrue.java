
import sleepgame.vessel;
import sleepgame.persoII;
import sleepgame.persoIII;
import sleepgame.persoIvy;
import sleepgame.espera;
import sleepgame.loja;
import sleepgame.bancodedados;


public class sleepGametrue extends javax.swing.JFrame {
    private static final int metaPontos = 500;
    private vessel personagemAtual = new vessel("Vessel", 1);
    private int pontos = bancodedados.lerPontos();
    private int pontosBase = 1;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(sleepGametrue.class.getName());
    private loja joja;
    
    
    
    public sleepGametrue() {
        initComponents();
        joja = new loja();
        persoII.setVisible(false);
        persoIII.setVisible(false);
        persoIvy.setVisible(false);
        persoEsp.setVisible(false);
        String listaDesbloqueados = bancodedados.lerDesbloqueados();
        if (listaDesbloqueados.contains("II")){
            persoII.setVisible(true);
        }
        if (listaDesbloqueados.contains("III")){
            persoIII.setVisible(true);
        }
        if (listaDesbloqueados.contains("Ivy")){
            persoIvy.setVisible(true);
        }
        if (listaDesbloqueados.contains("Espera")){
            persoEsp.setVisible(true);
        }
        String nomePersonagem = bancodedados.lerPersonagem();
        if (nomePersonagem == null) nomePersonagem = "Vessel";
        switch(nomePersonagem){
            case "II":
                this.personagemAtual = new persoII();
                //this.personagemAtual.desbloquear();
                break;
            case "III":
                this.personagemAtual = new persoIII();
                //this.personagemAtual.desbloquear();
                break;
            case "Ivy":
                this.personagemAtual = new persoIvy();
                //this.personagemAtual = new persoIvy();
                break;
            case "Espera":
                this.personagemAtual = new espera();
                break;
        }
        txtPontos.setText("Pontos: " + this.pontos);
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnshows = new javax.swing.JButton();
        txtPontos = new javax.swing.JLabel("Pontos" + this.pontos);
        persoVessel = new javax.swing.JLabel();
        persoII = new javax.swing.JLabel();
        persoIII = new javax.swing.JLabel();
        persoIvy = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        btnLoja = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        persoEsp = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnshows.setText("Fazer show!");
        btnshows.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnshowsActionPerformed(evt);
            }
        });

        txtPontos.setText(null);

        persoVessel.setText("Vessel");

        persoII.setText("II");

        persoIII.setText("III");

        persoIvy.setText("IVy");

        jLabel1.setFont(new java.awt.Font("SimSun-ExtB", 3, 24)); // NOI18N
        jLabel1.setText("Sleep Token");

        btnLoja.setText("Loja");
        btnLoja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLojaActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        persoEsp.setText("Espera");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnReset)
                .addGap(38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(persoEsp)
                        .addGap(98, 98, 98)
                        .addComponent(btnshows))
                    .addComponent(persoIvy)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(persoVessel)
                        .addGap(87, 87, 87)
                        .addComponent(jLabel1))
                    .addComponent(txtPontos)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(persoII)
                        .addComponent(persoIII))
                    .addComponent(btnLoja))
                .addContainerGap(148, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(txtPontos)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(persoVessel)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(persoII)
                .addGap(12, 12, 12)
                .addComponent(persoIII)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(persoIvy)
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnshows)
                    .addComponent(persoEsp))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(btnLoja)
                .addGap(22, 22, 22)
                .addComponent(btnReset)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    private void btnshowsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnshowsActionPerformed
        int ganho = personagemAtual.ganharPontos(1);
        String listaDesbloqueados = bancodedados.lerDesbloqueados();
        pontos += ganho;
        bancodedados.salvarPontos(pontos);
        txtPontos.setText("Pontos: " + pontos + "(+" + ganho + ")");
        String lista = bancodedados.lerDesbloqueados();
        if (pontos >= metaPontos && listaDesbloqueados.contains("II") && listaDesbloqueados.contains("III") && listaDesbloqueados.contains("Ivy") && listaDesbloqueados.contains("Espera")) {
        javax.swing.JOptionPane.showMessageDialog(this, "Parabéns! Você zerou o jogo! Sleep Token melhor banda do mundo!");
        this.pontos = 0;
        bancodedados.salvarPontos(0);
        bancodedados.salvarPersonagem("Vessel");
        bancodedados.resetarDesbloqueados();
        this.personagemAtual = new vessel("Vessel", 1);
        persoVessel.setVisible(true);
        persoII.setVisible(false);
        persoIII.setVisible(false);
        persoIvy.setVisible(false);
        System.exit(0);
        }
    }//GEN-LAST:event_btnshowsActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        this.pontos = 0;
        bancodedados.salvarPontos(0);
        bancodedados.salvarPersonagem("Vessel");
        bancodedados.resetarDesbloqueados();
        this.personagemAtual = new vessel("Vessel", 1);
        persoVessel.setVisible(true);
        persoII.setVisible(false);
        persoIII.setVisible(false);
        persoIvy.setVisible(false);
        persoEsp.setVisible(false);
        javax.swing.JOptionPane.showMessageDialog(this, "Jogo resetado!");
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnLojaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLojaActionPerformed
        lojaInter lojainter = new lojaInter();
        lojainter.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLojaActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new sleepGametrue().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLoja;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnshows;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel persoEsp;
    private javax.swing.JLabel persoII;
    private javax.swing.JLabel persoIII;
    private javax.swing.JLabel persoIvy;
    private javax.swing.JLabel persoVessel;
    private javax.swing.JLabel txtPontos;
    // End of variables declaration//GEN-END:variables
}
