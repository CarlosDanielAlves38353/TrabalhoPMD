package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Skin;
import TrabalhoPMD.modelo.Usuario;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;

import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class FrameGerenciarSkins extends javax.swing.JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Skin> daoSkin
            = BancoDados.getInstancia().getDAO(Skin.class);

    private JTable tabelaSkins;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> ordenadorTabela;

    private JTextField campoBusca;
    private JLabel labelTotal;

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    public FrameGerenciarSkins() {
        this(null);
    }

    public FrameGerenciarSkins(Usuario usuarioLogado) {

        this.usuarioLogado = usuarioLogado;

        setTitle("Skin Collection - Gerenciar skins");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);

        construirInterface();
        carregarSkins();
    }

    // =====================================
    // INTERFACE
    // =====================================
    private void construirInterface() {

        JPanel principal = new JPanel(new BorderLayout(0, 20));
        principal.setBackground(FUNDO);
        principal.setBorder(new EmptyBorder(25, 30, 25, 30));

        // Cabeçalho
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Gerenciar skins");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel("Consulte, cadastre e gerencie as skins do sistema.");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 110, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        JButton botaoVoltar = criarBotao("Voltar", AZUL);
        botaoVoltar.addActionListener(e -> voltarAoMenu());

        cabecalho.add(textos, BorderLayout.CENTER);
        cabecalho.add(botaoVoltar, BorderLayout.EAST);

        // Barra de busca
        JPanel barraBusca = new JPanel(new BorderLayout(10, 0));
        barraBusca.setOpaque(false);

        JPanel buscaEsquerda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buscaEsquerda.setOpaque(false);

        JLabel labelBusca = new JLabel("ID da skin:");
        labelBusca.setFont(new Font("SansSerif", Font.BOLD, 13));
        labelBusca.setForeground(AZUL);

        campoBusca = new JTextField(13);
        campoBusca.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoBusca.setPreferredSize(new Dimension(160, 36));
        campoBusca.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 222, 235)),
                new EmptyBorder(5, 10, 5, 10)));

        JButton botaoBuscar = criarBotao("Buscar", AZUL);
        JButton botaoLimpar = criarBotao("Limpar", new Color(115, 120, 140));

        botaoBuscar.addActionListener(e -> buscarSkin());
        botaoLimpar.addActionListener(e -> limparBusca());
        campoBusca.addActionListener(e -> buscarSkin());

        buscaEsquerda.add(labelBusca);
        buscaEsquerda.add(campoBusca);
        buscaEsquerda.add(botaoBuscar);
        buscaEsquerda.add(botaoLimpar);

        JButton botaoNova = criarBotao(" + Nova skin", AZUL);
        botaoNova.addActionListener(e -> novaSkin());

        barraBusca.add(buscaEsquerda, BorderLayout.WEST);
        barraBusca.add(botaoNova, BorderLayout.EAST);

        // Título da tabela
        JPanel topoTabela = new JPanel(new BorderLayout());
        topoTabela.setOpaque(false);

        JLabel tituloTabela = new JLabel("Skins cadastradas");
        tituloTabela.setFont(new Font("SansSerif", Font.BOLD, 16));
        tituloTabela.setForeground(AZUL);

        labelTotal = new JLabel("0 skins");
        labelTotal.setFont(new Font("SansSerif", Font.PLAIN, 12));
        labelTotal.setForeground(new Color(115, 115, 130));

        topoTabela.add(tituloTabela, BorderLayout.WEST);
        topoTabela.add(labelTotal, BorderLayout.EAST);

        // Tabela
        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Jogo", "Raridade"}, 0
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                return coluna == 0 ? Integer.class : String.class;
            }
        };

        tabelaSkins = new JTable(modeloTabela);
        tabelaSkins.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaSkins.setRowHeight(44);
        tabelaSkins.setBackground(BRANCO);
        tabelaSkins.setForeground(new Color(55, 57, 75));
        tabelaSkins.setSelectionBackground(new Color(230, 234, 255));
        tabelaSkins.setSelectionForeground(AZUL);
        tabelaSkins.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaSkins.setFillsViewportHeight(true);
        tabelaSkins.setShowGrid(false);
        tabelaSkins.setIntercellSpacing(new Dimension(0, 1));

        tabelaSkins.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabelaSkins.getTableHeader().setBackground(AZUL);
        tabelaSkins.getTableHeader().setForeground(BRANCO);
        tabelaSkins.getTableHeader().setPreferredSize(new Dimension(0, 38));

        // Ordenação por qualquer coluna (clique no cabeçalho)
        ordenadorTabela = new TableRowSorter<>(modeloTabela);
        tabelaSkins.setRowSorter(ordenadorTabela);

        DefaultTableCellRenderer renderizador = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tabela, Object valor, boolean selecionado,
                    boolean foco, int linha, int coluna) {

                super.getTableCellRendererComponent(
                        tabela, valor, selecionado, foco, linha, coluna);

                if (!selecionado) {
                    setBackground(linha % 2 == 0 ? BRANCO : new Color(248, 249, 255));
                    setForeground(new Color(55, 57, 75));
                }

                setBorder(new EmptyBorder(0, 12, 0, 12));

                return this;
            }
        };

        for (int i = 0; i < tabelaSkins.getColumnCount(); i++) {
            tabelaSkins.getColumnModel().getColumn(i).setCellRenderer(renderizador);
        }

        JScrollPane scrollTabela = new JScrollPane(tabelaSkins);
        scrollTabela.setBorder(new LineBorder(new Color(230, 230, 240)));
        scrollTabela.getViewport().setBackground(BRANCO);

        // Cartão da tabela
        JPanel cartaoTabela = new PainelArredondado(BRANCO, new Color(230, 232, 242));
        cartaoTabela.setLayout(new BorderLayout(0, 15));
        cartaoTabela.setBorder(new EmptyBorder(22, 22, 22, 22));
        cartaoTabela.add(topoTabela, BorderLayout.NORTH);
        cartaoTabela.add(scrollTabela, BorderLayout.CENTER);

        // Botões inferiores
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rodape.setOpaque(false);

        JButton botaoEditar = criarBotao("Editar selecionada", AZUL);
        JButton botaoExcluir = criarBotao("Excluir selecionada", new Color(160, 55, 70));
        JButton botaoAtualizar = criarBotao("Atualizar tabela", new Color(115, 120, 140));

        botaoEditar.addActionListener(e -> editarSkin());
        botaoExcluir.addActionListener(e -> excluirSkin());
        botaoAtualizar.addActionListener(e -> {
            limparBusca();
            carregarSkins();
        });

        rodape.add(botaoEditar);
        rodape.add(botaoExcluir);
        rodape.add(botaoAtualizar);

        // Organização final
        JPanel topo = new JPanel(new BorderLayout(0, 18));
        topo.setOpaque(false);
        topo.add(cabecalho, BorderLayout.NORTH);
        topo.add(barraBusca, BorderLayout.SOUTH);

        principal.add(topo, BorderLayout.NORTH);
        principal.add(cartaoTabela, BorderLayout.CENTER);
        principal.add(rodape, BorderLayout.SOUTH);

        setContentPane(principal);
    }

    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setForeground(BRANCO);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(10, 16, 10, 16));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    // =====================================
    // OPERAÇÕES
    // =====================================
    private void carregarSkins() {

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
            // Conjunto vazio: a tabela simplesmente fica vazia.
        }

        labelTotal.setText(
                modeloTabela.getRowCount()
                + (modeloTabela.getRowCount() == 1 ? " skin" : " skins")
        );
    }

    private void buscarSkin() {

        String texto = campoBusca.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ID que deseja buscar.");
            return;
        }

        try {

            int id = Integer.parseInt(texto);

            // Busca de verdade no DAO; lança exceção se o ID não existir
            daoSkin.buscar(id);

            ordenadorTabela.setRowFilter(
                    RowFilter.numberFilter(RowFilter.ComparisonType.EQUAL, id, 0)
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "O ID precisa ser um número inteiro.");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(this, "Nenhuma skin encontrada com esse ID.");
        }
    }

    private void limparBusca() {

        campoBusca.setText("");
        ordenadorTabela.setRowFilter(null);
    }

    private void novaSkin() {

        String[] dados = mostrarFormulario(null);

        if (dados == null) {
            return;
        }

        try {

            Skin nova = new Skin(proximoId(), dados[0], dados[1], dados[2], usuarioLogado);

            daoSkin.salvar(nova);

            carregarSkins();

            JOptionPane.showMessageDialog(this, "Skin cadastrada com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao cadastrar skin:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void editarSkin() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma skin na tabela.");
            return;
        }

        try {

            Skin existente = daoSkin.buscar(id);

            String[] dados = mostrarFormulario(existente);

            if (dados == null) {
                return;
            }

            existente.setNome(dados[0]);
            existente.setJogo(dados[1]);
            existente.setRaridade(dados[2]);

            daoSkin.atualizar(existente);

            carregarSkins();

            JOptionPane.showMessageDialog(this, "Skin atualizada com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar skin:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void excluirSkin() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma skin na tabela.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir a skin de ID " + id + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            daoSkin.apagar(id);

            carregarSkins();

            JOptionPane.showMessageDialog(this, "Skin excluída com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir skin:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private int proximoId() {

        int maiorId = 0;

        try {

            for (Skin s : daoSkin.carregar()) {
                if (s.getId() > maiorId) {
                    maiorId = s.getId();
                }
            }

        } catch (PersistenceException e) {
            // Nenhuma skin cadastrada ainda.
        }

        return maiorId + 1;
    }

    /**
     * Mostra o formulário e devolve {nome, jogo, raridade}, ou null se o
     * usuário cancelar. Se faltar algum campo, avisa e reabre o formulário
     * mantendo o que já foi digitado.
     */
    private String[] mostrarFormulario(Skin existente) {

        JTextField campoNome = new JTextField(existente == null ? "" : existente.getNome());
        JTextField campoJogo = new JTextField(existente == null ? "" : existente.getJogo());
        JTextField campoRaridade = new JTextField(existente == null ? "" : existente.getRaridade());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));

        formulario.add(new JLabel("Nome:"));
        formulario.add(campoNome);

        formulario.add(new JLabel("Jogo:"));
        formulario.add(campoJogo);

        formulario.add(new JLabel("Raridade:"));
        formulario.add(campoRaridade);

        while (true) {

            int resultado = JOptionPane.showConfirmDialog(
                    this,
                    formulario,
                    existente == null ? "Nova skin" : "Editar skin",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (resultado != JOptionPane.OK_OPTION) {
                return null;
            }

            String nome = campoNome.getText().trim();
            String jogo = campoJogo.getText().trim();
            String raridade = campoRaridade.getText().trim();

            if (nome.isEmpty() || jogo.isEmpty() || raridade.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o nome, o jogo e a raridade.");
                continue;
            }

            return new String[]{nome, jogo, raridade};
        }
    }

    private int obterIdSelecionado() {

        int linhaSelecionada = tabelaSkins.getSelectedRow();

        if (linhaSelecionada == -1) {
            return -1;
        }

        int linhaModelo = tabelaSkins.convertRowIndexToModel(linhaSelecionada);

        return (Integer) modeloTabela.getValueAt(linhaModelo, 0);
    }

    private void voltarAoMenu() {

        FrameMenuAdmin menu = new FrameMenuAdmin(usuarioLogado);

        menu.setLocationRelativeTo(null);
        menu.setVisible(true);

        this.dispose();
    }

    // =====================================
    // PAINEL ARREDONDADO
    // =====================================
    private class PainelArredondado extends JPanel {

        private final Color corFundo;
        private final Color corBorda;

        public PainelArredondado(Color fundo, Color borda) {
            this.corFundo = fundo;
            this.corBorda = borda;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(corFundo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.setColor(corBorda);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarSkins().setVisible(true));
    }
}