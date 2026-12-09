package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Avaliacao;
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
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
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

public class FrameGerenciarAvaliacoes extends javax.swing.JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Avaliacao> daoAvaliacao
            = BancoDados.getInstancia().getDAO(Avaliacao.class);
    private final EntidadeDAO<Usuario> daoUsuario
            = BancoDados.getInstancia().getDAO(Usuario.class);
    private final EntidadeDAO<Skin> daoSkin
            = BancoDados.getInstancia().getDAO(Skin.class);

    private JTable tabelaAvaliacoes;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> ordenadorTabela;

    private JTextField campoBusca;
    private JLabel labelTotal;

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    public FrameGerenciarAvaliacoes() {
        this(null);
    }

    public FrameGerenciarAvaliacoes(Usuario usuarioLogado) {

        this.usuarioLogado = usuarioLogado;

        setTitle("Skin Collection - Gerenciar avaliações");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);

        construirInterface();
        carregarAvaliacoes();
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

        JLabel titulo = new JLabel("Gerenciar avaliações");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel("Consulte, cadastre e gerencie as avaliações das skins.");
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

        JLabel labelBusca = new JLabel("ID da avaliação:");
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

        botaoBuscar.addActionListener(e -> buscarAvaliacao());
        botaoLimpar.addActionListener(e -> limparBusca());
        campoBusca.addActionListener(e -> buscarAvaliacao());

        buscaEsquerda.add(labelBusca);
        buscaEsquerda.add(campoBusca);
        buscaEsquerda.add(botaoBuscar);
        buscaEsquerda.add(botaoLimpar);

        JButton botaoNova = criarBotao(" + Nova avaliação", AZUL);
        botaoNova.addActionListener(e -> novaAvaliacao());

        barraBusca.add(buscaEsquerda, BorderLayout.WEST);
        barraBusca.add(botaoNova, BorderLayout.EAST);

        // Título da tabela
        JPanel topoTabela = new JPanel(new BorderLayout());
        topoTabela.setOpaque(false);

        JLabel tituloTabela = new JLabel("Avaliações cadastradas");
        tituloTabela.setFont(new Font("SansSerif", Font.BOLD, 16));
        tituloTabela.setForeground(AZUL);

        labelTotal = new JLabel("0 avaliações");
        labelTotal.setFont(new Font("SansSerif", Font.PLAIN, 12));
        labelTotal.setForeground(new Color(115, 115, 130));

        topoTabela.add(tituloTabela, BorderLayout.WEST);
        topoTabela.add(labelTotal, BorderLayout.EAST);

        // Tabela
        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Usuário", "Skin", "Nota", "Comentário"}, 0
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                // ID e nota ordenam como número
                return (coluna == 0 || coluna == 3) ? Integer.class : String.class;
            }
        };

        tabelaAvaliacoes = new JTable(modeloTabela);
        tabelaAvaliacoes.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaAvaliacoes.setRowHeight(44);
        tabelaAvaliacoes.setBackground(BRANCO);
        tabelaAvaliacoes.setForeground(new Color(55, 57, 75));
        tabelaAvaliacoes.setSelectionBackground(new Color(230, 234, 255));
        tabelaAvaliacoes.setSelectionForeground(AZUL);
        tabelaAvaliacoes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaAvaliacoes.setFillsViewportHeight(true);
        tabelaAvaliacoes.setShowGrid(false);
        tabelaAvaliacoes.setIntercellSpacing(new Dimension(0, 1));

        tabelaAvaliacoes.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabelaAvaliacoes.getTableHeader().setBackground(AZUL);
        tabelaAvaliacoes.getTableHeader().setForeground(BRANCO);
        tabelaAvaliacoes.getTableHeader().setPreferredSize(new Dimension(0, 38));

        // Ordenação por qualquer coluna (clique no cabeçalho)
        ordenadorTabela = new TableRowSorter<>(modeloTabela);
        tabelaAvaliacoes.setRowSorter(ordenadorTabela);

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

        for (int i = 0; i < tabelaAvaliacoes.getColumnCount(); i++) {
            tabelaAvaliacoes.getColumnModel().getColumn(i).setCellRenderer(renderizador);
        }

        // Larguras iniciais (o comentário fica com o espaço que sobrar)
        tabelaAvaliacoes.getColumnModel().getColumn(0).setPreferredWidth(60);
        tabelaAvaliacoes.getColumnModel().getColumn(1).setPreferredWidth(170);
        tabelaAvaliacoes.getColumnModel().getColumn(2).setPreferredWidth(220);
        tabelaAvaliacoes.getColumnModel().getColumn(3).setPreferredWidth(70);
        tabelaAvaliacoes.getColumnModel().getColumn(4).setPreferredWidth(340);

        JScrollPane scrollTabela = new JScrollPane(tabelaAvaliacoes);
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

        botaoEditar.addActionListener(e -> editarAvaliacao());
        botaoExcluir.addActionListener(e -> excluirAvaliacao());
        botaoAtualizar.addActionListener(e -> {
            limparBusca();
            carregarAvaliacoes();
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
    private void carregarAvaliacoes() {

        modeloTabela.setRowCount(0);

        try {

            Avaliacao[] avaliacoes = daoAvaliacao.carregar();

            for (Avaliacao a : avaliacoes) {
                modeloTabela.addRow(new Object[]{
                    a.getId(),
                    a.getUsuario() != null ? a.getUsuario().getNome() : "Anônimo",
                    a.getSkin() != null ? a.getSkin().getNome() : "Sem skin",
                    a.getNota(),
                    a.getComentario() == null ? "" : a.getComentario()
                });
            }

        } catch (PersistenceException e) {
            // Conjunto vazio: a tabela simplesmente fica vazia.
        }

        labelTotal.setText(
                modeloTabela.getRowCount()
                + (modeloTabela.getRowCount() == 1 ? " avaliação" : " avaliações")
        );
    }

    private void buscarAvaliacao() {

        String texto = campoBusca.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ID que deseja buscar.");
            return;
        }

        try {

            int id = Integer.parseInt(texto);

            // Busca de verdade no DAO; lança exceção se o ID não existir
            daoAvaliacao.buscar(id);

            ordenadorTabela.setRowFilter(
                    RowFilter.numberFilter(RowFilter.ComparisonType.EQUAL, id, 0)
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "O ID precisa ser um número inteiro.");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(this, "Nenhuma avaliação encontrada com esse ID.");
        }
    }

    private void limparBusca() {

        campoBusca.setText("");
        ordenadorTabela.setRowFilter(null);
    }

    private void novaAvaliacao() {

        Usuario[] usuarios = listarUsuarios();
        Skin[] skins = listarSkins();

        if (usuarios.length == 0 || skins.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Para criar uma avaliação é preciso ter pelo menos\n"
                    + "um usuário e uma skin cadastrados."
            );
            return;
        }

        JComboBox<Usuario> comboUsuario = new JComboBox<>(usuarios);
        JComboBox<Skin> comboSkin = new JComboBox<>(skins);

        configurarRenderizador(comboUsuario);
        configurarRenderizador(comboSkin);

        // Já deixa o usuário logado selecionado, se ele existir na lista
        if (usuarioLogado != null) {
            comboUsuario.setSelectedItem(usuarioLogado);
        }

        JTextField campoNota = new JTextField();
        JTextField campoComentario = new JTextField();

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));

        formulario.add(new JLabel("Usuário:"));
        formulario.add(comboUsuario);

        formulario.add(new JLabel("Skin:"));
        formulario.add(comboSkin);

        formulario.add(new JLabel("Nota (0 a 10):"));
        formulario.add(campoNota);

        formulario.add(new JLabel("Comentário:"));
        formulario.add(campoComentario);

        while (true) {

            int resultado = JOptionPane.showConfirmDialog(
                    this,
                    formulario,
                    "Nova avaliação",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (resultado != JOptionPane.OK_OPTION) {
                return;
            }

            Integer nota = lerNota(campoNota.getText());

            if (nota == null) {
                continue; // avisou o problema; reabre o formulário
            }

            try {

                Avaliacao nova = new Avaliacao(
                        proximoId(),
                        (Usuario) comboUsuario.getSelectedItem(),
                        (Skin) comboSkin.getSelectedItem(),
                        nota,
                        campoComentario.getText().trim()
                );

                daoAvaliacao.salvar(nova);

                carregarAvaliacoes();

                JOptionPane.showMessageDialog(this, "Avaliação cadastrada com sucesso!");

            } catch (PersistenceException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao cadastrar avaliação:\n" + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            return;
        }
    }

    private void editarAvaliacao() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma avaliação na tabela.");
            return;
        }

        try {

            Avaliacao existente = daoAvaliacao.buscar(id);

            JTextField campoNota = new JTextField(String.valueOf(existente.getNota()));
            JTextField campoComentario = new JTextField(
                    existente.getComentario() == null ? "" : existente.getComentario());

            JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));

            formulario.add(new JLabel("Usuário:"));
            formulario.add(new JLabel(existente.getUsuario() != null
                    ? existente.getUsuario().getNome() : "Anônimo"));

            formulario.add(new JLabel("Skin:"));
            formulario.add(new JLabel(existente.getSkin() != null
                    ? existente.getSkin().getNome() : "Sem skin"));

            formulario.add(new JLabel("Nota (0 a 10):"));
            formulario.add(campoNota);

            formulario.add(new JLabel("Comentário:"));
            formulario.add(campoComentario);

            while (true) {

                int resultado = JOptionPane.showConfirmDialog(
                        this,
                        formulario,
                        "Editar avaliação",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (resultado != JOptionPane.OK_OPTION) {
                    return;
                }

                Integer nota = lerNota(campoNota.getText());

                if (nota == null) {
                    continue; // avisou o problema; reabre o formulário
                }

                existente.setNota(nota);
                existente.setComentario(campoComentario.getText().trim());

                daoAvaliacao.atualizar(existente);

                carregarAvaliacoes();

                JOptionPane.showMessageDialog(this, "Avaliação atualizada com sucesso!");

                return;
            }

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar avaliação:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void excluirAvaliacao() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma avaliação na tabela.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir a avaliação de ID " + id + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            daoAvaliacao.apagar(id);

            carregarAvaliacoes();

            JOptionPane.showMessageDialog(this, "Avaliação excluída com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir avaliação:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // AUXILIARES
    // =====================================
    /**
     * Calcula o próximo ID livre. Se ainda não existe nenhuma avaliação (o DAO
     * lança exceção quando está vazio), o primeiro ID é 1.
     */
    private int proximoId() {

        int maiorId = 0;

        try {

            for (Avaliacao a : daoAvaliacao.carregar()) {
                if (a.getId() > maiorId) {
                    maiorId = a.getId();
                }
            }

        } catch (PersistenceException e) {
            // Nenhuma avaliação cadastrada ainda.
        }

        return maiorId + 1;
    }

    /**
     * Converte o texto digitado em nota. Se for inválido, avisa o problema e
     * devolve null.
     */
    private Integer lerNota(String texto) {

        texto = texto.trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite a nota.");
            return null;
        }

        try {

            int nota = Integer.parseInt(texto);

            if (nota < 0 || nota > 10) {
                JOptionPane.showMessageDialog(this, "A nota deve estar entre 0 e 10.");
                return null;
            }

            return nota;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "A nota precisa ser um número inteiro.");
            return null;
        }
    }

    private Usuario[] listarUsuarios() {

        try {
            return daoUsuario.carregar();
        } catch (PersistenceException e) {
            return new Usuario[0];
        }
    }

    private Skin[] listarSkins() {

        try {
            return daoSkin.carregar();
        } catch (PersistenceException e) {
            return new Skin[0];
        }
    }

    /**
     * Os toString() de Usuario e Skin são caixas de várias linhas; na lista
     * suspensa mostramos só "ID - Nome".
     */
    private void configurarRenderizador(JComboBox<?> combo) {

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {

                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, foco);

                if (valor instanceof Usuario) {

                    Usuario u = (Usuario) valor;
                    setText(u.getId() + " - " + u.getNome());

                } else if (valor instanceof Skin) {

                    Skin s = (Skin) valor;
                    setText(s.getId() + " - " + s.getNome()
                            + (s.getJogo() != null ? " (" + s.getJogo() + ")" : ""));
                }

                return this;
            }
        });
    }

    private int obterIdSelecionado() {

        int linhaSelecionada = tabelaAvaliacoes.getSelectedRow();

        if (linhaSelecionada == -1) {
            return -1;
        }

        int linhaModelo = tabelaAvaliacoes.convertRowIndexToModel(linhaSelecionada);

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
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarAvaliacoes().setVisible(true));
    }
}