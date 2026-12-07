
package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.modelo.Colecao;
import TrabalhoPMD.modelo.Usuario;
import TrabalhoPMD.dados.PersistenceException;
import javax.swing.JOptionPane;
/**
 *
 * @author rodolfolcf
 */
public class FrameGerenciarColecoes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameGerenciarColecoes.class.getName());
    private TrabalhoPMD.modelo.Usuario usuarioLogado;
    private final EntidadeDAO<Colecao> daoColecao = BancoDados.getInstancia().getDAO(Colecao.class);
    
    
    
    public FrameGerenciarColecoes() {
        this(null);
    }
    
    public FrameGerenciarColecoes(Usuario usuario) {
        initComponents();
        this.usuarioLogado = usuario;
        setTitle("Skin Collection - Gerenciar Coleções");
        setLocationRelativeTo(null);
        carregarColecoes();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("                Gerenciar Coleções");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Usuario", "Nome da coleção", "Qtd de Itens"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton2.setText("Novo");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Editar");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Excluir");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Voltar");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 104, Short.MAX_VALUE))
                .addGap(23, 23, 23))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(257, 257, 257)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(297, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 357, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        String nome = javax.swing.JOptionPane.showInputDialog(this, "Nome da nova coleção:");
        if (nome != null && !nome.isEmpty()) {
            try {
                int id = 1;
                try {
                    for (Colecao c : daoColecao.carregar()) {
                        if (c.getId() >= id) id = c.getId() + 1;
                    }
            } catch (PersistenceException e) {
                // se o conj estiver vazio n faz nada e continua id=1
            }
            
            Colecao nova = new Colecao(id, usuarioLogado, nome);
            daoColecao.salvar(nova);
            daoColecao.persistir();
            carregarColecoes(); 
            javax.swing.JOptionPane.showMessageDialog(this, "Coleção criada com sucesso!");
            
        }catch (PersistenceException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
        }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        new FrameMenuAdmin(usuarioLogado).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int linha = jTable1.getSelectedRow();
        
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma coleção na tabela para editar.");
            return;
        }

        int linhaModelo = jTable1.convertRowIndexToModel(linha);
        int id = (int) jTable1.getModel().getValueAt(linhaModelo, 0);
        try {
            Colecao colecao = daoColecao.buscar(id);
            String novoNome = javax.swing.JOptionPane.showInputDialog(this, "Digite o novo nome da coleção:", colecao.getNome());

            if (novoNome != null && !novoNome.trim().isEmpty()) {
                colecao.setNome(novoNome);
                daoColecao.atualizar(colecao);
                daoColecao.persistir();
                carregarColecoes();
                javax.swing.JOptionPane.showMessageDialog(this, "Coleção atualizada com sucesso!");
        }
    } catch (PersistenceException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao editar: " + e.getMessage());
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        int linha = jTable1.getSelectedRow();
        
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma coleção na tabela para excluir.");
            return;
        }

        int linhaModelo = jTable1.convertRowIndexToModel(linha);
        int id = (int) jTable1.getModel().getValueAt(linhaModelo, 0);
        String nomeColecao = (String) jTable1.getModel().getValueAt(linhaModelo, 2);

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir essa coleção:\n\"" + nomeColecao + "\"?", "Confirmar Exclusão", 
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                daoColecao.apagar(id);
                daoColecao.persistir();
                carregarColecoes();
                javax.swing.JOptionPane.showMessageDialog(this, "Coleção excluída com sucesso!");
            } catch (PersistenceException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage());
            }
        }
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
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarColecoes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
    
    private void carregarColecoes() {
        
        javax.swing.table.DefaultTableModel modeloTabela = 
            (javax.swing.table.DefaultTableModel) jTable1.getModel();
        
        modeloTabela.setRowCount(0);
        
        try {
            Colecao[] colecoes = daoColecao.carregar();
            for (Colecao c : colecoes) {
                modeloTabela.addRow(new Object[]{
                    c.getId(),
                    c.getUsuario() != null ? c.getUsuario().getNome() : "Sem dono",
                    c.getNome(),
                    c.getItens().size()
                });
            }
        } catch (Exception e) {
        }
    }
}
