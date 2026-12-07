
package TrabalhoPMD.visao;

import TrabalhoPMD.modelo.Usuario;
import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Skin;
import javax.swing.table.DefaultTableModel;

public class FrameGerenciarSkins extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameGerenciarSkins.class.getName());
    private Usuario usuarioLogado;
    private final EntidadeDAO<Skin> daoSkin = BancoDados.getInstancia().getDAO(Skin.class);
    
    
    public FrameGerenciarSkins() {
        this(null);
    }

    public FrameGerenciarSkins(Usuario usuarioLogado) {
        initComponents();
        this.usuarioLogado = usuarioLogado;
        setTitle("Skin Collection - Gerenciar Skins");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        carregarSkins();
    }

    private void carregarSkins() {
    DefaultTableModel modeloTabela = (DefaultTableModel) jTable1.getModel();
    modeloTabela.setRowCount(0);
    try {
        Skin[] skins = daoSkin.carregar();
        for (Skin s : skins) {
            modeloTabela.addRow(new Object[]{
                s.getId(),
                s.getNome(),
                s.getJogo(),
                s.getRaridade()
            });
        }
    } catch (PersistenceException e) {
        // P/ a tabela vazia
    }
}
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("        Gerenciar Skins");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nome da Skin", "Jogo", "Raridade"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Novo");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Editar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Excluir");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Voltar");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(363, 363, 363))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(125, 125, 125)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 57, Short.MAX_VALUE)
                .addGap(22, 22, 22))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int linha = jTable1.getSelectedRow();
        
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma skin na tabela.");
            return;
        }

        int linhaModelo = jTable1.convertRowIndexToModel(linha);
        int id = (int) jTable1.getModel().getValueAt(linhaModelo, 0);
        String nomeSkin = (String) jTable1.getModel().getValueAt(linhaModelo, 1);

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this, "Excluir a skin \"" + nomeSkin + "\"?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                daoSkin.apagar(id);
                daoSkin.persistir();
                carregarSkins();
                javax.swing.JOptionPane.showMessageDialog(this, "Skin excluída!");
            } catch (PersistenceException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        javax.swing.JTextField txtNome = new javax.swing.JTextField();
        javax.swing.JTextField txtJogo = new javax.swing.JTextField();
        javax.swing.JTextField txtRaridade = new javax.swing.JTextField();
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridLayout(0, 2, 5, 5));
        painel.add(new javax.swing.JLabel("Nome:"));
        painel.add(txtNome);
        painel.add(new javax.swing.JLabel("Jogo:"));
        painel.add(txtJogo);
        painel.add(new javax.swing.JLabel("Raridade:"));
        painel.add(txtRaridade);

        int opcao = javax.swing.JOptionPane.showConfirmDialog(this, painel, "Nova Skin", javax.swing.JOptionPane.OK_CANCEL_OPTION);

        if (opcao == javax.swing.JOptionPane.OK_OPTION) {
            String nome = txtNome.getText().trim();
            String jogo = txtJogo.getText().trim();
            String raridade = txtRaridade.getText().trim();
            
            if (nome.isEmpty() || jogo.isEmpty() || raridade.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            try {
                int id = 1;
                try {
                    for (Skin s : daoSkin.carregar()) {
                        if (s.getId() >= id) id = s.getId() + 1;
                    }
                } catch (PersistenceException e) {}

                Skin nova = new Skin(id, nome, jogo, raridade, usuarioLogado);
                daoSkin.salvar(nova);
                daoSkin.persistir();
                carregarSkins();
                javax.swing.JOptionPane.showMessageDialog(this, "Skin cadastrada com sucesso!");
            } catch (PersistenceException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
            }
        } 
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int linha = jTable1.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma skin na tabela.");
            return;
        }

        int linhaModelo = jTable1.convertRowIndexToModel(linha);
        int id = (int) jTable1.getModel().getValueAt(linhaModelo, 0);

        try {
            Skin skin = daoSkin.buscar(id);
            javax.swing.JTextField txtNome = new javax.swing.JTextField(skin.getNome());
            javax.swing.JTextField txtJogo = new javax.swing.JTextField(skin.getJogo());
            javax.swing.JTextField txtRaridade = new javax.swing.JTextField(skin.getRaridade());
            javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridLayout(0, 2, 5, 5));
            painel.add(new javax.swing.JLabel("Nome:"));
            painel.add(txtNome);
            painel.add(new javax.swing.JLabel("Jogo:"));
            painel.add(txtJogo);
            painel.add(new javax.swing.JLabel("Raridade:"));
            painel.add(txtRaridade);

            int opcao = javax.swing.JOptionPane.showConfirmDialog(this, painel, 
                "Editar Skin", javax.swing.JOptionPane.OK_CANCEL_OPTION);

            if (opcao == javax.swing.JOptionPane.OK_OPTION) {
                skin.setNome(txtNome.getText().trim());
                skin.setJogo(txtJogo.getText().trim());
                skin.setRaridade(txtRaridade.getText().trim());
                daoSkin.atualizar(skin);
                daoSkin.persistir();
                carregarSkins();
                javax.swing.JOptionPane.showMessageDialog(this, "Skin atualizada!");
            }
        } catch (PersistenceException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao editar: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        new FrameMenuAdmin(usuarioLogado).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarSkins().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
