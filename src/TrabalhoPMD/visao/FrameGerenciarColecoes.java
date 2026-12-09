package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Colecao;
import TrabalhoPMD.modelo.Usuario;
import TrabalhoPMD.modelo.ItemColecao;
import TrabalhoPMD.modelo.Skin;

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
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JSplitPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class FrameGerenciarColecoes extends javax.swing.JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Colecao> daoColecao = BancoDados.getInstancia().getDAO(Colecao.class);

    private JTable tabelaColecoes;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> ordenadorTabela;

    private JTextField campoBusca;
    private JLabel labelTotal;
    private JPanel painelSkins;
    private JLabel labelTituloSkins;

    // Cache das imagens já baixadas (só é usado na thread da interface)
    private final Map<String, ImageIcon> cacheImagens = new HashMap<>();

    // Baixa as imagens em segundo plano, sem travar a tela
    private final ExecutorService carregadorImagens = Executors.newFixedThreadPool(4, r -> {
        Thread t = new Thread(r);
        t.setDaemon(true);
        return t;
    });

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    public FrameGerenciarColecoes() {
        this(null);
    }

    public FrameGerenciarColecoes(Usuario usuarioLogado) {

        this.usuarioLogado = usuarioLogado;

        setTitle("Skin Collection - Gerenciar coleções");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1050, 800);
        setMinimumSize(new Dimension(900, 680));
        setLocationRelativeTo(null);

        construirInterface();
        carregarColecoes();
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

        JLabel titulo = new JLabel("Gerenciar coleções");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel("Consulte, cadastre e gerencie as coleções do sistema.");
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

        JLabel labelBusca = new JLabel("ID da coleção:");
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

        botaoBuscar.addActionListener(e -> buscarColecao());
        botaoLimpar.addActionListener(e -> limparBusca());
        campoBusca.addActionListener(e -> buscarColecao());

        buscaEsquerda.add(labelBusca);
        buscaEsquerda.add(campoBusca);
        buscaEsquerda.add(botaoBuscar);
        buscaEsquerda.add(botaoLimpar);

        JButton botaoNova = criarBotao(" + Nova coleção", AZUL);
        botaoNova.addActionListener(e -> novaColecao());

        barraBusca.add(buscaEsquerda, BorderLayout.WEST);
        barraBusca.add(botaoNova, BorderLayout.EAST);

        // Título da tabela
        JPanel topoTabela = new JPanel(new BorderLayout());
        topoTabela.setOpaque(false);

        JLabel tituloTabela = new JLabel("Coleções cadastradas");
        tituloTabela.setFont(new Font("SansSerif", Font.BOLD, 16));
        tituloTabela.setForeground(AZUL);

        labelTotal = new JLabel("0 coleções");
        labelTotal.setFont(new Font("SansSerif", Font.PLAIN, 12));
        labelTotal.setForeground(new Color(115, 115, 130));

        topoTabela.add(tituloTabela, BorderLayout.WEST);
        topoTabela.add(labelTotal, BorderLayout.EAST);

        // Tabela
        modeloTabela = new DefaultTableModel(
                new Object[] { "ID", "Usuário", "Nome da coleção", "Qtd. de itens" }, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                // ID e quantidade ordenam como número
                return (coluna == 0 || coluna == 3) ? Integer.class : String.class;
            }
        };

        tabelaColecoes = new JTable(modeloTabela);
        tabelaColecoes.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaColecoes.setRowHeight(44);
        tabelaColecoes.setBackground(BRANCO);
        tabelaColecoes.setForeground(new Color(55, 57, 75));
        tabelaColecoes.setSelectionBackground(new Color(230, 234, 255));
        tabelaColecoes.setSelectionForeground(AZUL);
        tabelaColecoes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaColecoes.setFillsViewportHeight(true);
        tabelaColecoes.setShowGrid(false);
        tabelaColecoes.setIntercellSpacing(new Dimension(0, 1));

        tabelaColecoes.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabelaColecoes.getTableHeader().setBackground(AZUL);
        tabelaColecoes.getTableHeader().setForeground(BRANCO);
        tabelaColecoes.getTableHeader().setPreferredSize(new Dimension(0, 38));

        // Ordenação por qualquer coluna (clique no cabeçalho)
        ordenadorTabela = new TableRowSorter<>(modeloTabela);
        tabelaColecoes.setRowSorter(ordenadorTabela);

         // Ao selecionar uma coleção, mostra as skins dela
        tabelaColecoes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarSkinsDaColecao();
            }
        });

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

        for (int i = 0; i < tabelaColecoes.getColumnCount(); i++) {
            tabelaColecoes.getColumnModel().getColumn(i).setCellRenderer(renderizador);
        }

        JScrollPane scrollTabela = new JScrollPane(tabelaColecoes);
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

        botaoEditar.addActionListener(e -> editarColecao());
        botaoExcluir.addActionListener(e -> excluirColecao());
        botaoAtualizar.addActionListener(e -> {
            limparBusca();
            carregarColecoes();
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
        JPanel cartaoSkins = construirPainelSkins();

        cartaoTabela.setMinimumSize(new Dimension(0, 200));
        cartaoSkins.setMinimumSize(new Dimension(0, 200));

        JSplitPane divisor = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT, cartaoTabela, cartaoSkins);
        divisor.setResizeWeight(0.55);
        divisor.setDividerSize(12);
        divisor.setBorder(null);
        divisor.setBackground(FUNDO);
        divisor.setContinuousLayout(true);

        principal.add(divisor, BorderLayout.CENTER);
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
    // SKINS DA COLEÇÃO SELECIONADA
    // =====================================
    private JPanel construirPainelSkins() {

        labelTituloSkins = new JLabel("Skins da coleção");
        labelTituloSkins.setFont(new Font("SansSerif", Font.BOLD, 16));
        labelTituloSkins.setForeground(AZUL);

        painelSkins = new JPanel();
        painelSkins.setLayout(new BoxLayout(painelSkins, BoxLayout.X_AXIS));
        painelSkins.setBackground(BRANCO);
        painelSkins.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(
                painelSkins,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(new LineBorder(new Color(230, 230, 240)));
        scroll.getViewport().setBackground(BRANCO);
        scroll.getHorizontalScrollBar().setUnitIncrement(24);

        JPanel cartao = new PainelArredondado(BRANCO, new Color(230, 232, 242));
        cartao.setLayout(new BorderLayout(0, 12));
        cartao.setBorder(new EmptyBorder(18, 22, 18, 22));
        cartao.add(labelTituloSkins, BorderLayout.NORTH);
        cartao.add(scroll, BorderLayout.CENTER);

        mostrarMensagemSkins("Clique em uma coleção da tabela para ver as skins dela.");

        return cartao;
    }

    private void mostrarMensagemSkins(String mensagem) {

        painelSkins.removeAll();

        JLabel aviso = new JLabel(mensagem);
        aviso.setFont(new Font("SansSerif", Font.PLAIN, 13));
        aviso.setForeground(new Color(115, 115, 130));

        painelSkins.add(aviso);
        painelSkins.revalidate();
        painelSkins.repaint();
    }

    private void mostrarSkinsDaColecao() {

        if (painelSkins == null) {
            return;
        }

        int id = obterIdSelecionado();

        if (id == -1) {
            labelTituloSkins.setText("Skins da coleção");
            mostrarMensagemSkins("Clique em uma coleção da tabela para ver as skins dela.");
            return;
        }

        try {

            Colecao colecao = daoColecao.buscar(id);
            List<ItemColecao> itens = colecao.getItens();

            labelTituloSkins.setText(
                    "Skins da coleção \"" + colecao.getNome() + "\" (" + itens.size() + ")");

            if (itens.isEmpty()) {
                mostrarMensagemSkins("Esta coleção ainda não tem skins.");
                return;
            }

            painelSkins.removeAll();

            for (ItemColecao item : itens) {
                if (item.getSkin() != null) {
                    painelSkins.add(criarCartaoSkin(item));
                    painelSkins.add(Box.createHorizontalStrut(12));
                }
            }

            painelSkins.revalidate();
            painelSkins.repaint();

        } catch (PersistenceException e) {

            mostrarMensagemSkins("Não foi possível carregar as skins desta coleção.");
        }
    }

    private JPanel criarCartaoSkin(ItemColecao item) {

        Skin skin = item.getSkin();

        JPanel cartao = new JPanel(new BorderLayout(0, 8));
        cartao.setBackground(new Color(248, 249, 255));
        cartao.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(225, 228, 242)),
                new EmptyBorder(10, 10, 10, 10)));

        Dimension tamanho = new Dimension(190, 215);
        cartao.setPreferredSize(tamanho);
        cartao.setMinimumSize(tamanho);
        cartao.setMaximumSize(tamanho);

        JLabel imagem = new JLabel("Carregando...", SwingConstants.CENTER);
        imagem.setFont(new Font("SansSerif", Font.PLAIN, 11));
        imagem.setForeground(new Color(130, 130, 145));
        imagem.setPreferredSize(new Dimension(170, 110));

        String jogo = skin.getJogo() == null ? "-" : skin.getJogo();
        String raridade = skin.getRaridade() == null ? "-" : skin.getRaridade();

        JLabel nome = new JLabel(skin.getNome());
        nome.setFont(new Font("SansSerif", Font.BOLD, 13));
        nome.setForeground(AZUL);
        nome.setToolTipText(skin.getNome());
        nome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel detalhes = new JLabel(jogo + " • " + raridade);
        detalhes.setFont(new Font("SansSerif", Font.PLAIN, 11));
        detalhes.setForeground(new Color(115, 115, 130));
        detalhes.setToolTipText(jogo + " • " + raridade);
        detalhes.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel quantidade = new JLabel("Quantidade: " + item.getQuantidade());
        quantidade.setFont(new Font("SansSerif", Font.PLAIN, 11));
        quantidade.setForeground(new Color(115, 115, 130));
        quantidade.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.add(nome);
        info.add(Box.createVerticalStrut(3));
        info.add(detalhes);
        info.add(Box.createVerticalStrut(3));
        info.add(quantidade);

        cartao.add(imagem, BorderLayout.NORTH);
        cartao.add(info, BorderLayout.CENTER);

        carregarImagem(skin.getImagemUrl(), imagem);

        return cartao;
    }

    private void carregarImagem(String urlTexto, JLabel destino) {

        if (urlTexto == null || urlTexto.isBlank()) {
            destino.setText("Sem imagem");
            return;
        }

        ImageIcon emCache = cacheImagens.get(urlTexto);

        if (emCache != null) {
            destino.setText("");
            destino.setIcon(emCache);
            return;
        }

        carregadorImagens.submit(() -> {

            ImageIcon icone = baixarImagem(urlTexto);

            SwingUtilities.invokeLater(() -> {
                if (icone != null) {
                    cacheImagens.put(urlTexto, icone);
                    destino.setText("");
                    destino.setIcon(icone);
                } else {
                    destino.setText("Sem imagem");
                }
            });
        });
    }

    // Roda fora da thread da interface. Devolve null se não conseguir baixar.
    private ImageIcon baixarImagem(String urlTexto) {

        try {

            URLConnection conexao = URI.create(urlTexto).toURL().openConnection();
            conexao.setConnectTimeout(5000);
            conexao.setReadTimeout(8000);
            conexao.setRequestProperty("User-Agent", "Mozilla/5.0");

            try (InputStream entrada = conexao.getInputStream()) {

                BufferedImage original = ImageIO.read(entrada);

                if (original == null) {
                    return null;
                }

                // Cabe em 170x110 mantendo a proporção
                double escala = Math.min(
                        170.0 / original.getWidth(),
                        110.0 / original.getHeight());

                int largura = Math.max(1, (int) (original.getWidth() * escala));
                int altura = Math.max(1, (int) (original.getHeight() * escala));

                Image reduzida = original.getScaledInstance(
                        largura, altura, Image.SCALE_SMOOTH);

                return new ImageIcon(reduzida);
            }

        } catch (Exception e) {
            return null;
        }
    }

    // =====================================
    // OPERAÇÕES
    // =====================================
    private void carregarColecoes() {

        modeloTabela.setRowCount(0);

        try {

            Colecao[] colecoes = daoColecao.carregar();

            for (Colecao c : colecoes) {
                modeloTabela.addRow(new Object[] {
                        c.getId(),
                        c.getUsuario() != null ? c.getUsuario().getNome() : "Sem dono",
                        c.getNome(),
                        c.getItens().size()
                });
            }

        } catch (PersistenceException e) {
            // Conjunto vazio: a tabela simplesmente fica vazia.
        }

        labelTotal.setText(
                modeloTabela.getRowCount()
                        + (modeloTabela.getRowCount() == 1 ? " coleção" : " coleções"));
    }

    private void buscarColecao() {

        String texto = campoBusca.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ID que deseja buscar.");
            return;
        }

        try {

            int id = Integer.parseInt(texto);

            // Busca de verdade no DAO; lança exceção se o ID não existir
            daoColecao.buscar(id);

            ordenadorTabela.setRowFilter(
                    RowFilter.numberFilter(RowFilter.ComparisonType.EQUAL, id, 0));

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "O ID precisa ser um número inteiro.");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(this, "Nenhuma coleção encontrada com esse ID.");
        }
    }

    private void limparBusca() {

        campoBusca.setText("");
        ordenadorTabela.setRowFilter(null);
    }

    private void novaColecao() {

        String nome = pedirNome("Nova coleção", "");

        if (nome == null) {
            return;
        }

        try {

            Colecao nova = new Colecao(proximoId(), usuarioLogado, nome);

            daoColecao.salvar(nova);

            carregarColecoes();

            JOptionPane.showMessageDialog(this, "Coleção criada com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao criar coleção:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarColecao() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma coleção na tabela.");
            return;
        }

        try {

            Colecao existente = daoColecao.buscar(id);

            String novoNome = pedirNome("Editar coleção", existente.getNome());

            if (novoNome == null) {
                return;
            }

            existente.setNome(novoNome);

            daoColecao.atualizar(existente);

            carregarColecoes();

            JOptionPane.showMessageDialog(this, "Coleção atualizada com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar coleção:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirColecao() {

        int id = obterIdSelecionado();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma coleção na tabela.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir a coleção de ID " + id + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            daoColecao.apagar(id);

            carregarColecoes();

            JOptionPane.showMessageDialog(this, "Coleção excluída com sucesso!");

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir coleção:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private int proximoId() {

        int maiorId = 0;

        try {

            for (Colecao c : daoColecao.carregar()) {
                if (c.getId() > maiorId) {
                    maiorId = c.getId();
                }
            }

        } catch (PersistenceException e) {
            // Nenhuma coleção cadastrada ainda.
        }

        return maiorId + 1;
    }

    /**
     * Pede o nome da coleção. Devolve o nome digitado, ou null se o usuário
     * cancelar. Se o nome vier vazio, avisa e reabre mantendo o que foi digitado.
     */
    private String pedirNome(String tituloJanela, String nomeInicial) {

        JTextField campoNome = new JTextField(nomeInicial);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));
        formulario.add(new JLabel("Nome da coleção:"));
        formulario.add(campoNome);

        while (true) {

            int resultado = JOptionPane.showConfirmDialog(
                    this,
                    formulario,
                    tituloJanela,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (resultado != JOptionPane.OK_OPTION) {
                return null;
            }

            String nome = campoNome.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite o nome da coleção.");
                continue;
            }

            return nome;
        }
    }

    private int obterIdSelecionado() {

        int linhaSelecionada = tabelaColecoes.getSelectedRow();

        if (linhaSelecionada == -1) {
            return -1;
        }

        int linhaModelo = tabelaColecoes.convertRowIndexToModel(linhaSelecionada);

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
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(corFundo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.setColor(corBorda);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrameGerenciarColecoes().setVisible(true));
    }
}