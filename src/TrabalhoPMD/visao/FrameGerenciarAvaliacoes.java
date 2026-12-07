
package TrabalhoPMD.visao;


public class FrameGerenciarAvaliacoes extends javax.swing.JFrame {
    private final TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Avaliacao> daoAvaliacao = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Avaliacao.class);
    private final TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Usuario> daoUsuario = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Usuario.class);
    private final TrabalhoPMD.dados.EntidadeDAO<TrabalhoPMD.modelo.Skin> daoSkin = TrabalhoPMD.dados.BancoDados.getInstancia().getDAO(TrabalhoPMD.modelo.Skin.class);
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameGerenciarAvaliacoes.class.getName());

    
    public FrameGerenciarAvaliacoes() {
        this(null);
    }

    public FrameGerenciarAvaliacoes(TrabalhoPMD.modelo.Usuario usuario) {
        initComponents();
        setLocationRelativeTo(null);
        carregarAvaliacoes();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaAvaliacoes = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabelaAvaliacoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Usuario", "Skin", "Nota", "Comentario"
            }
        ));
        jScrollPane1.setViewportView(tabelaAvaliacoes);

        jLabel1.setText("        Gerenciar Avaliacoes");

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
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(303, 303, 303)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 731, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        javax.swing.JComboBox<TrabalhoPMD.modelo.Usuario> comboUsuario = new javax.swing.JComboBox<>();
        javax.swing.JComboBox<TrabalhoPMD.modelo.Skin> comboSearch = new javax.swing.JComboBox<>();
        javax.swing.JTextField txtNota = new javax.swing.JTextField();
        javax.swing.JTextField txtComentario = new javax.swing.JTextField();

        try{
            for (TrabalhoPMD.modelo.Usuario u : daoUsuario.carregar()) comboUsuario.addItem(u);
            for (TrabalhoPMD.modelo.Skin s : daoSkin.carregar()) comboSearch.addItem(s);
        }catch(TrabalhoPMD.dados.PersistenceException e){
        
        }

        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridLayout(0, 2, 5, 5));
        painel.add(new javax.swing.JLabel("Usuário:")); painel.add(comboUsuario);
        painel.add(new javax.swing.JLabel("Skin:")); painel.add(comboSearch);
        painel.add(new javax.swing.JLabel("Nota (0-10):")); painel.add(txtNota);
        painel.add(new javax.swing.JLabel("Comentário:")); painel.add(txtComentario);

        int opcao = javax.swing.JOptionPane.showConfirmDialog(this, painel, "Nova Avaliação", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if(opcao == javax.swing.JOptionPane.OK_OPTION){
            try{
                TrabalhoPMD.modelo.Usuario u = (TrabalhoPMD.modelo.Usuario) comboUsuario.getSelectedItem();
                TrabalhoPMD.modelo.Skin s = (TrabalhoPMD.modelo.Skin) comboSearch.getSelectedItem();
                int nota = Integer.parseInt(txtNota.getText());
                
                int id = 1;
                for (TrabalhoPMD.modelo.Avaliacao a : daoAvaliacao.carregar()){
                    if (a.getId() >= id){
                        id = a.getId() + 1;
                    }
                }

                TrabalhoPMD.modelo.Avaliacao nova = new TrabalhoPMD.modelo.Avaliacao(id, u, s, nota, txtComentario.getText());
                daoAvaliacao.salvar(nova);
                daoAvaliacao.persistir();
                carregarAvaliacoes();
                javax.swing.JOptionPane.showMessageDialog(this, "Avaliação cadastrada!");
            }catch(Exception e){
                javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int linha = tabelaAvaliacoes.getSelectedRow();
        if(linha == -1){
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma avaliação.");
            
            return;
        }

        int id = (int) tabelaAvaliacoes.getModel().getValueAt(tabelaAvaliacoes.convertRowIndexToModel(linha), 0);

        try{
            TrabalhoPMD.modelo.Avaliacao a = daoAvaliacao.buscar(id);
            javax.swing.JTextField txtNota = new javax.swing.JTextField(String.valueOf(a.getNota()));
            javax.swing.JTextField txtComentario = new javax.swing.JTextField(a.getComentario());

            javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridLayout(0, 2, 5, 5));
            painel.add(new javax.swing.JLabel("Nota:")); painel.add(txtNota);
            painel.add(new javax.swing.JLabel("Comentário:")); painel.add(txtComentario);

            int opcao = javax.swing.JOptionPane.showConfirmDialog(this, painel, "Editar Avaliação", javax.swing.JOptionPane.OK_CANCEL_OPTION);
            if(opcao == javax.swing.JOptionPane.OK_OPTION){
                a.setNota(Integer.parseInt(txtNota.getText()));
                a.setComentario(txtComentario.getText());
                daoAvaliacao.atualizar(a);
                daoAvaliacao.persistir();
                carregarAvaliacoes();
            }
        }catch(Exception e){
            javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
        
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int linha = tabelaAvaliacoes.getSelectedRow();
        if (linha == -1){
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma avaliação.");
            
            return;
        }

        int id = (int) tabelaAvaliacoes.getModel().getValueAt(tabelaAvaliacoes.convertRowIndexToModel(linha), 0);
        
        if(javax.swing.JOptionPane.showConfirmDialog(this, "Excluir esta avaliação?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION) == javax.swing.JOptionPane.YES_OPTION) {
            try{
                daoAvaliacao.apagar(id);
                daoAvaliacao.persistir();
                carregarAvaliacoes();
            }catch(TrabalhoPMD.dados.PersistenceException e){
                javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        new FrameMenuAdmin(null).setVisible(true); 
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
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarAvaliacoes().setVisible(true));
    }
    
        private void carregarAvaliacoes() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tabelaAvaliacoes.getModel();
        model.setRowCount(0);
        try{
            TrabalhoPMD.modelo.Avaliacao[] avaliacoes = daoAvaliacao.carregar();
            for(TrabalhoPMD.modelo.Avaliacao a : avaliacoes){
                model.addRow(new Object[]{
                    a.getId(),
                    a.getUsuario() != null ? a.getUsuario().getNome() : "Anônimo",
                    a.getSkin() != null ? a.getSkin().getNome() : "Sem skin",
                    a.getNota(),
                    a.getComentario()
                });
            }
        }catch(TrabalhoPMD.dados.PersistenceException e){
            
        }
    }
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaAvaliacoes;
    // End of variables declaration//GEN-END:variables
}
