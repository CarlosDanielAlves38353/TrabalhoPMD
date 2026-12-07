
package TrabalhoPMD.visao;

import java.awt.Color;
import java.awt.Font;
import TrabalhoPMD.modelo.Usuario;

public class FrameUsuarioMenu extends javax.swing.JFrame {
    
private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameUsuarioMenu.class.getName());
private Usuario usuarioLogado;

    public FrameUsuarioMenu(){
    this(null);
}

public FrameUsuarioMenu(Usuario usuario) {

    initComponents();

    this.usuarioLogado = usuario;

    setTitle("Skin Collection - Usuário");
    setLocationRelativeTo(null);

    jPanel1.setBackground(new Color(201, 214, 255));

    Labeltitulo();
    DesingBotInserir();
    DesingBotALter();
    DesingBotApag();
    DesingBotID();
    DesingBotTds();
    DesingBotVoltar();
    DesingBotAlterar();
    DesingBotQuestionario();
}

 private void Labeltitulo() {

    TituloUsuario.setFont(new Font("Arial", Font.BOLD, 30));
    TituloUsuario.setForeground(Color.white);

    if (usuarioLogado != null) {

        TituloUsuario.setText(
                "Olá, " + usuarioLogado.getNome()
        );

    } else {

        TituloUsuario.setText("Menu do Usuário");
    }
}
  
    private void DesingBotInserir(){
      ButIns.setText("Inserir");
      ButIns.setBackground(Color.white);
      ButIns.setFont(new Font("Arial", Font.BOLD, 16));
      ButIns.setBorderPainted(false);
      ButIns.setFocusPainted(false);
   
   }
    private void DesingBotALter(){
      CaixaBtn.setText("Abrir caixas");
      CaixaBtn.setBackground(Color.white);
      CaixaBtn.setFont(new Font("Arial", Font.BOLD, 16));
      CaixaBtn.setBorderPainted(false);
      CaixaBtn.setFocusPainted(false);
   
   }
       private void DesingBotApag(){
      ButApag.setText("Apagar");
      ButApag.setBackground(Color.white);
      ButApag.setFont(new Font("Arial", Font.BOLD, 16));
      ButApag.setBorderPainted(false);
      ButApag.setFocusPainted(false);
   
   }
      private void DesingBotID(){
      ButID.setText("Visualizar por ID");
      ButID.setBackground(Color.white);
      ButID.setFont(new Font("Arial", Font.BOLD, 16));
      ButID.setBorderPainted(false);
      ButID.setFocusPainted(false);
   
   }
    private void DesingBotTds(){
      ButTDS.setText("Visualizar todos os Usuários");
      ButTDS.setBackground(Color.white);
      ButTDS.setFont(new Font("Arial", Font.BOLD, 16));
      ButTDS.setBorderPainted(false);
      ButTDS.setFocusPainted(false);
   
   }
       private void DesingBotVoltar(){
      ButVoltar.setText("Voltar");
      ButVoltar.setBackground(Color.white);
      ButVoltar.setFont(new Font("Arial", Font.BOLD, 16));
      ButVoltar.setBorderPainted(false);
      ButVoltar.setFocusPainted(false);
      
   }
       private void DesingBotAlterar() {
    ButAlt1.setText("Alterar");
    ButAlt1.setBackground(Color.white);
    ButAlt1.setFont(new Font("Arial", Font.BOLD, 16));
    ButAlt1.setBorderPainted(false);
    ButAlt1.setFocusPainted(false);
    }
 
       private void DesingBotQuestionario() {
    btnQuestionario.setText("Questionário");
    btnQuestionario.setBackground(Color.white);
    btnQuestionario.setFont(new Font("Arial", Font.BOLD, 16));
    btnQuestionario.setBorderPainted(false);
    btnQuestionario.setFocusPainted(false);
}
       
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        ButIns = new javax.swing.JButton();
        CaixaBtn = new javax.swing.JButton();
        ButVoltar = new javax.swing.JButton();
        ButApag = new javax.swing.JButton();
        ButID = new javax.swing.JButton();
        ButTDS = new javax.swing.JButton();
        TituloUsuario = new javax.swing.JLabel();
        ButAlt1 = new javax.swing.JButton();
        btnQuestionario = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        ButIns.setText("Inserir");
        ButIns.addActionListener(this::ButInsActionPerformed);

        CaixaBtn.setText("Abrir Caixas");
        CaixaBtn.addActionListener(this::CaixaBtnActionPerformed);

        ButVoltar.setText("Voltar");
        ButVoltar.addActionListener(this::ButVoltarActionPerformed);

        ButApag.setText("Apagar");
        ButApag.addActionListener(this::ButApagActionPerformed);

        ButID.setText("Visualizar por ID");
        ButID.addActionListener(this::ButIDActionPerformed);

        ButTDS.setText("Visualizar todos os usuarios");
        ButTDS.addActionListener(this::ButTDSActionPerformed);

        TituloUsuario.setText("jLabel1");

        ButAlt1.setText("Alterar");
        ButAlt1.addActionListener(this::ButAlt1ActionPerformed);

        btnQuestionario.setText("Questionario");
        btnQuestionario.addActionListener(this::btnQuestionarioActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(ButIns, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 153, Short.MAX_VALUE)
                        .addComponent(ButApag, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ButAlt1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ButTDS, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ButID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CaixaBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(124, 124, 124))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(ButVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(311, 311, 311)
                        .addComponent(TituloUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(304, 304, 304)
                        .addComponent(btnQuestionario, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(TituloUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButIns, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ButApag, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButAlt1, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ButID, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButTDS, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CaixaBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnQuestionario, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 79, Short.MAX_VALUE)
                .addComponent(ButVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CaixaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CaixaBtnActionPerformed

        TelaCaixasVisual tela = new TelaCaixasVisual(usuarioLogado);

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_CaixaBtnActionPerformed

    private void ButIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButIDActionPerformed
        String input = javax.swing.JOptionPane.showInputDialog(this, "Digite o ID do usuário que deseja visualizar:");
    
        if (input != null && !input.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(input);
            
                TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Usuario> daoUsuario = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Usuario.class);
                TrabalhoPMD.modelo.Usuario u = daoUsuario.buscar(id);
            
            
                if (u != null) {
                    String mensagem = "ID: " + u.getId() + "\n"
                                    + "Nome: " + u.getNome() + "\n"
                                    + "E-mail: " + u.getEmail() + "\n"
                                    + "Perfil: " + u.getPerfil();
                                
                    javax.swing.JOptionPane.showMessageDialog(this, mensagem, "Usuário Encontrado", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Usuário não encontrado", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            
            }catch(NumberFormatException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Digite um número válido para o ID", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            }catch (Exception e){
                javax.swing.JOptionPane.showMessageDialog(this, "Usuário não encontrado", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_ButIDActionPerformed

    private void ButAlt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButAlt1ActionPerformed
        new FrameAlterar(usuarioLogado).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButAlt1ActionPerformed

    private void btnQuestionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuestionarioActionPerformed
        TelaQuestionario tela = new TelaQuestionario(usuarioLogado); 
        tela.setLocationRelativeTo(null);
        tela.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnQuestionarioActionPerformed

    private void ButInsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButInsActionPerformed
        new FrameInsere().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButInsActionPerformed

    private void ButApagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButApagActionPerformed
        
        if (usuarioLogado == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Nenhum usuário logado.");
        return;
    }

    int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this, "Tem certeza que deseja apagar a sua conta?\nEssa ação não pode ser desfeita.", "Confirmar Exclusão", javax.swing.JOptionPane.YES_NO_OPTION,javax.swing.JOptionPane.WARNING_MESSAGE);

    if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
        try {
            TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Usuario> daoUsuario = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Usuario.class);
            
            daoUsuario.apagar(usuarioLogado.getId());
            daoUsuario.persistir();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Sua conta foi apagada com sucesso!");
            
            new FramePrincipal().setVisible(true);
            this.dispose();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao apagar conta: " + e.getMessage());
        }
    }
        
    }//GEN-LAST:event_ButApagActionPerformed

    private void ButTDSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButTDSActionPerformed
        try {
            TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Usuario> daoUsuario = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Usuario.class);
            TrabalhoPMD.modelo.Usuario[] usuarios = daoUsuario.carregar();
        
            StringBuilder lista = new StringBuilder("Usuários Cadastrados:\n\n");
            for (TrabalhoPMD.modelo.Usuario u : usuarios) {
                lista.append("ID: ").append(u.getId())
                     .append(" | Nome: ").append(u.getNome())
                     .append(" | E-mail: ").append(u.getEmail())
                     .append(" | Perfil: ").append(u.getPerfil())
                     .append("\n");
            }   
        
            if (usuarios.length == 0) {
                lista.append("Nenhum usuário cadastrado.");
            }
        
            javax.swing.JOptionPane.showMessageDialog(this, lista.toString(), "Lista de Usuários", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        
        } catch (Exception e){
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar usuários: " + e.getMessage());
        }
    }//GEN-LAST:event_ButTDSActionPerformed

    private void ButVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButVoltarActionPerformed
        new FramePrincipal().setVisible(true); 
        this.dispose();
    }//GEN-LAST:event_ButVoltarActionPerformed

  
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
        java.awt.EventQueue.invokeLater(() -> new FrameUsuarioMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButAlt1;
    private javax.swing.JButton ButApag;
    private javax.swing.JButton ButID;
    private javax.swing.JButton ButIns;
    private javax.swing.JButton ButTDS;
    private javax.swing.JButton ButVoltar;
    private javax.swing.JButton CaixaBtn;
    private javax.swing.JLabel TituloUsuario;
    private javax.swing.JButton btnQuestionario;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
