package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Usuario;
import TrabalhoPMD.modelo.Colecao;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FrameUsuarioMenu extends JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Usuario> daoUsuario = BancoDados.getInstancia().getDAO(Usuario.class);

    private final EntidadeDAO<Colecao> daoColecao = BancoDados.getInstancia().getDAO(Colecao.class);

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    public FrameUsuarioMenu() {
        this(null);
    }

    public FrameUsuarioMenu(Usuario usuario) {

        this.usuarioLogado = usuario;

        setTitle("Skin Collection - Usuário");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 720);
        setMinimumSize(new Dimension(800, 660));
        setLocationRelativeTo(null);

        construirInterface();
    }

    // =====================================
    // INTERFACE
    // =====================================
    private void construirInterface() {

        JPanel principal = new JPanel(new BorderLayout(0, 28));
        principal.setBackground(FUNDO);
        principal.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Cabeçalho
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        String textoTitulo = (usuarioLogado != null && usuarioLogado.getNome() != null)
                ? "Olá, " + usuarioLogado.getNome()
                : "Menu do usuário";

        JLabel titulo = new JLabel(textoTitulo);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel("O que você quer fazer hoje?");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 110, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        // Exibe o saldo de moedas do usuário que está logado.
        int quantidadeMoedas = usuarioLogado != null
                ? usuarioLogado.getMoedas()
                : 0;

        JLabel lblMoedas = new JLabel(
                "◈ " + quantidadeMoedas + " MOEDAS");
        lblMoedas.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblMoedas.setForeground(new Color(170, 125, 20));
        lblMoedas.setOpaque(true);
        lblMoedas.setBackground(new Color(255, 247, 220));
        lblMoedas.setBorder(new EmptyBorder(10, 14, 10, 14));

        JButton botaoSair = criarBotao("Sair", AZUL);
        botaoSair.addActionListener(e -> sair());

        // Agrupa o saldo e o botão sair no lado direito do cabeçalho.
        JPanel painelDireito = new JPanel(
                new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));
        painelDireito.setOpaque(false);
        painelDireito.add(lblMoedas);
        painelDireito.add(botaoSair);

        cabecalho.add(textos, BorderLayout.CENTER);
        cabecalho.add(painelDireito, BorderLayout.EAST);

        // Cartões de navegação
        JPanel grade = new JPanel(new GridLayout(0, 3, 16, 16));
        grade.setOpaque(false);

        grade.add(new CartaoMenu(
                "Abrir caixas",
                "Abra caixas e ganhe skins para a sua coleção.",
                () -> abrir(new TelaCaixasVisual(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Explorar skins",
                "Navegue pelas skins com imagem e adicione à coleção.",
                () -> abrir(new FrameExplorarSkins(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Criar minha coleção",
                "Crie outra coleção para sua conta, mesmo que já tenha uma.",
                () -> criarColecaoUsuario(this)));

        grade.add(new CartaoMenu(
                "Minhas coleções",
                "Veja todas as suas coleções e edite as existentes.",
                () -> visualizarColecoesUsuario()));

        grade.add(new CartaoMenu(
                "Questionário",
                "Responda ao questionário do sistema.",
                () -> abrir(new TelaQuestionario(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Alterar meus dados",
                "Atualize os dados da sua conta.",
                () -> abrir(new FrameAlterar(usuarioLogado))));


        grade.add(new CartaoMenu(
                "Apagar minha conta",
                "Exclua a sua conta definitivamente.",
                () -> apagarConta()));

        principal.add(cabecalho, BorderLayout.NORTH);
        principal.add(grade, BorderLayout.CENTER);

        setContentPane(principal);
    }

    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setForeground(BRANCO);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(10, 22, 10, 22));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    // =====================================
    // NAVEGAÇÃO
    // =====================================
    private void abrir(JFrame tela) {

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);

        this.dispose();
    }

    private void sair() {

        new FramePrincipal().setVisible(true);

        this.dispose();
    }

    // =====================================
    // OPERAÇÕES
    // =====================================
    // =====================================
    // GERENCIAMENTO DAS COLEÇÕES DO USUÁRIO
    // =====================================
    private boolean criarColecaoUsuario(Component componentePai) {

        if (usuarioLogado == null) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "É necessário entrar em uma conta para criar uma coleção.",
                    "Usuário não identificado",
                    JOptionPane.WARNING_MESSAGE);

            return false;
        }

        String nome = JOptionPane.showInputDialog(
                componentePai,
                "Digite o nome da nova coleção:",
                "Minha Coleção");

        if (nome == null) {
            return false;
        }

        nome = nome.trim();

        if (nome.isEmpty()) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "O nome da coleção não pode ficar vazio.",
                    "Nome inválido",
                    JOptionPane.WARNING_MESSAGE);

            return false;
        }

        try {

            // Recupera o usuário persistido para vincular a coleção à conta correta.
            Usuario usuarioBanco = daoUsuario.buscar(usuarioLogado.getId());
            Colecao[] colecoes = carregarTodasColecoes();

            int maiorId = 0;
            Colecao primeiraColecaoDoUsuario = null;

            // O ID é calculado considerando todas as coleções do sistema.
            // A conta pode possuir várias coleções.
            for (Colecao colecao : colecoes) {

                if (colecao == null) {
                    continue;
                }

                if (colecao.getId() > maiorId) {
                    maiorId = colecao.getId();
                }

                if (colecaoPertenceAoUsuario(colecao, usuarioBanco)
                        && primeiraColecaoDoUsuario == null) {
                    primeiraColecaoDoUsuario = colecao;
                }
            }

            // Mantém o atributo antigo de Usuario apontando para uma coleção
            // principal, sem impedir que outras sejam criadas.
            if (usuarioBanco.getColecao() == null
                    && primeiraColecaoDoUsuario != null) {

                usuarioBanco.setColecao(primeiraColecaoDoUsuario);
                usuarioLogado.setColecao(primeiraColecaoDoUsuario);
                daoUsuario.atualizar(usuarioBanco);
                daoUsuario.persistir();
            }

            Colecao novaColecao = new Colecao(
                    maiorId + 1,
                    usuarioBanco,
                    nome);

            // Cada coleção guarda o usuário que a criou.
            daoColecao.salvar(novaColecao);
            daoColecao.persistir();

            // Se for a primeira coleção, também registra o vínculo no usuário.
            if (usuarioBanco.getColecao() == null) {
                usuarioBanco.setColecao(novaColecao);
                daoUsuario.atualizar(usuarioBanco);
                daoUsuario.persistir();
            }

            usuarioLogado.setColecao(usuarioBanco.getColecao());

            JOptionPane.showMessageDialog(
                    componentePai,
                    "A coleção \"" + nome + "\" foi criada com sucesso!",
                    "Coleção criada",
                    JOptionPane.INFORMATION_MESSAGE);

            return true;

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "Não foi possível criar sua coleção:\n" + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    // Abre uma janela com somente as coleções pertencentes ao usuário logado.
    private void visualizarColecoesUsuario() {

        if (usuarioLogado == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Entre em uma conta para visualizar suas coleções.",
                    "Usuário não identificado",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        JDialog dialogo = new JDialog(this, "Minhas coleções", true);
        dialogo.setSize(650, 420);
        dialogo.setMinimumSize(new Dimension(550, 350));
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout(12, 12));

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] { "ID", "Nome da coleção", "Quantidade de itens" }, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                return coluna == 0 || coluna == 2 ? Integer.class : String.class;
            }
        };

        JLabel statusColecoes = new JLabel(" ");
        statusColecoes.setBorder(new EmptyBorder(12, 12, 0, 12));

        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(28);
        tabela.setAutoCreateRowSorter(true);
        tabela.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(new EmptyBorder(12, 12, 0, 12));

        JPanel botoes = new JPanel(new GridLayout(1, 3, 10, 0));
        botoes.setBorder(new EmptyBorder(0, 12, 12, 12));

        JButton botaoNova = criarBotao("Nova coleção", AZUL);
        JButton botaoEditar = criarBotao("Editar selecionada", AZUL);
        JButton botaoFechar = criarBotao("Fechar", AZUL);

        botaoNova.addActionListener(e -> {
            if (criarColecaoUsuario(dialogo)) {
                carregarTabelaColecoes(modelo, statusColecoes, dialogo);
            }
        });

        botaoEditar.addActionListener(e -> editarColecaoSelecionada(tabela, modelo, statusColecoes, dialogo));

        botaoFechar.addActionListener(e -> dialogo.dispose());

        botoes.add(botaoNova);
        botoes.add(botaoEditar);
        botoes.add(botaoFechar);

        dialogo.add(statusColecoes, BorderLayout.NORTH);
        dialogo.add(rolagem, BorderLayout.CENTER);
        dialogo.add(botoes, BorderLayout.SOUTH);

        carregarTabelaColecoes(modelo, statusColecoes, dialogo);
        dialogo.setVisible(true);
    }

    // Atualiza a tabela com as coleções do usuário logado.
    private void carregarTabelaColecoes(
            DefaultTableModel modelo,
            JLabel statusColecoes,
            Component componentePai) {

        modelo.setRowCount(0);

        try {

            Usuario usuarioBanco = daoUsuario.buscar(usuarioLogado.getId());

            for (Colecao colecao : carregarTodasColecoes()) {

                if (colecao == null
                        || !colecaoPertenceAoUsuario(colecao, usuarioBanco)) {
                    continue;
                }

                int quantidadeItens = colecao.getItens() == null
                        ? 0
                        : colecao.getItens().size();

                modelo.addRow(new Object[] {
                        colecao.getId(),
                        colecao.getNome(),
                        quantidadeItens
                });
            }

            if (modelo.getRowCount() == 0) {
                statusColecoes.setText("Você ainda não possui coleções.");
            } else {
                statusColecoes.setText("Total de coleções: " + modelo.getRowCount());
            }

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "Não foi possível carregar suas coleções:\n" + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Edita apenas uma coleção que realmente pertença ao usuário logado.
    private void editarColecaoSelecionada(
            JTable tabela,
            DefaultTableModel modelo,
            JLabel statusColecoes,
            Component componentePai) {

        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada == -1) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "Selecione uma coleção na tabela para editar.",
                    "Nenhuma coleção selecionada",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int linhaModelo = tabela.convertRowIndexToModel(linhaSelecionada);
        Object valorId = modelo.getValueAt(linhaModelo, 0);

        if (!(valorId instanceof Integer)) {
            return;
        }

        int id = (Integer) valorId;

        try {

            Usuario usuarioBanco = daoUsuario.buscar(usuarioLogado.getId());
            Colecao colecao = daoColecao.buscar(id);

            if (!colecaoPertenceAoUsuario(colecao, usuarioBanco)) {

                JOptionPane.showMessageDialog(
                        componentePai,
                        "Você não pode editar uma coleção de outra conta.",
                        "Acesso não permitido",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            String novoNome = JOptionPane.showInputDialog(
                    componentePai,
                    "Digite o novo nome da coleção:",
                    colecao.getNome());

            if (novoNome == null) {
                return;
            }

            novoNome = novoNome.trim();

            if (novoNome.isEmpty()) {

                JOptionPane.showMessageDialog(
                        componentePai,
                        "O nome da coleção não pode ficar vazio.",
                        "Nome inválido",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            colecao.setNome(novoNome);
            daoColecao.atualizar(colecao);
            daoColecao.persistir();

            carregarTabelaColecoes(modelo, statusColecoes, componentePai);

            JOptionPane.showMessageDialog(
                    componentePai,
                    "Coleção atualizada com sucesso!",
                    "Alteração realizada",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    componentePai,
                    "Não foi possível editar a coleção:\n" + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Carrega o DAO de coleções, tratando o caso em que ainda está vazio.
    private Colecao[] carregarTodasColecoes() throws PersistenceException {

        try {
            return daoColecao.carregar();
        } catch (PersistenceException e) {
            if ("CARREGAR TODOS".equals(e.getOperacao())) {
                return new Colecao[0];
            }
            throw e;
        }
    }

    // Verifica a propriedade pelo ID do usuário, sem depender da mesma instância.
    private boolean colecaoPertenceAoUsuario(Colecao colecao, Usuario usuario) {

        if (colecao == null || usuario == null) {
            return false;
        }

        if (colecao.getUsuario() != null) {
            return colecao.getUsuario().getId() == usuario.getId();
        }

        // Compatibilidade com coleções antigas que estejam vinculadas
        // somente pelo atributo Colecao armazenado em Usuario.
        return usuario.getColecao() != null
                && usuario.getColecao().getId() == colecao.getId();
    }

    private void visualizarPorId() {

        String texto = JOptionPane.showInputDialog(
                this, "Digite o ID do usuário que deseja visualizar:");

        if (texto == null || texto.trim().isEmpty()) {
            return;
        }

        try {

            int id = Integer.parseInt(texto.trim());

            Usuario u = daoUsuario.buscar(id);

            String mensagem = "ID: " + u.getId() + "\n"
                    + "Nome: " + u.getNome() + "\n"
                    + "E-mail: " + u.getEmail() + "\n"
                    + "Perfil: " + u.getPerfil();

            JOptionPane.showMessageDialog(
                    this, mensagem, "Usuário encontrado", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "O ID precisa ser um número inteiro.", "Aviso", JOptionPane.WARNING_MESSAGE);

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this, "Usuário não encontrado.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void visualizarTodos() {

        Usuario[] usuarios;

        try {
            usuarios = daoUsuario.carregar();
        } catch (PersistenceException e) {
            JOptionPane.showMessageDialog(this, "Nenhum usuário cadastrado.");
            return;
        }

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] { "ID", "Nome", "E-mail", "Perfil" }, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                return coluna == 0 ? Integer.class : String.class;
            }
        };

        for (Usuario u : usuarios) {
            modelo.addRow(new Object[] {
                    u.getId(),
                    u.getNome(),
                    u.getEmail(),
                    String.valueOf(u.getPerfil())
            });
        }

        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(28);
        tabela.setAutoCreateRowSorter(true); // clique no cabeçalho para ordenar

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setPreferredSize(new Dimension(600, 300));

        JOptionPane.showMessageDialog(
                this, scroll, "Lista de usuários", JOptionPane.PLAIN_MESSAGE);
    }

    private void apagarConta() {

        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(this, "Nenhum usuário logado.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja apagar a sua conta?\nEssa ação não pode ser desfeita.",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            daoUsuario.apagar(usuarioLogado.getId());

            JOptionPane.showMessageDialog(this, "Sua conta foi apagada com sucesso!");

            new FramePrincipal().setVisible(true);
            this.dispose();

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao apagar conta:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =====================================
    // CARTÃO DO MENU (clicável, com destaque ao passar o mouse)
    // =====================================
    private class CartaoMenu extends JPanel {

        private boolean destacado = false;

        public CartaoMenu(String titulo, String descricao, Runnable acao) {

            setOpaque(false);
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(new EmptyBorder(18, 26, 18, 26));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel labelTitulo = new JLabel(titulo);
            labelTitulo.setFont(new Font("SansSerif", Font.BOLD, 17));
            labelTitulo.setForeground(AZUL);
            labelTitulo.setAlignmentX(LEFT_ALIGNMENT);

            JLabel labelDescricao = new JLabel(descricao);
            labelDescricao.setFont(new Font("SansSerif", Font.PLAIN, 12));
            labelDescricao.setForeground(new Color(110, 110, 125));
            labelDescricao.setAlignmentX(LEFT_ALIGNMENT);

            add(Box.createVerticalGlue());
            add(labelTitulo);
            add(Box.createVerticalStrut(6));
            add(labelDescricao);
            add(Box.createVerticalGlue());

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    destacado = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    destacado = false;
                    repaint();
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    acao.run();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(destacado ? new Color(236, 240, 255) : BRANCO);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.setColor(destacado ? AZUL : new Color(230, 232, 242));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrameUsuarioMenu().setVisible(true));
    }
}