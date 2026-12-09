package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Perfil;
import TrabalhoPMD.modelo.Usuario;

import java.awt.BorderLayout;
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
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class FrameMenuAdmin extends JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Usuario> daoUsuario
            = BancoDados.getInstancia().getDAO(Usuario.class);

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    private static final String REGEX_EMAIL = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";

    public FrameMenuAdmin() {
        this(null);
    }

    public FrameMenuAdmin(Usuario usuario) {

        this.usuarioLogado = usuario;

        setTitle("Skin Collection - Administrador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 640);
        setMinimumSize(new Dimension(800, 580));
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
                : "Painel administrativo";

        JLabel titulo = new JLabel(textoTitulo);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel("Escolha uma área para gerenciar o sistema.");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 110, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        JButton botaoSair = criarBotao("Sair", AZUL);
        botaoSair.addActionListener(e -> sair());

        cabecalho.add(textos, BorderLayout.CENTER);
        cabecalho.add(botaoSair, BorderLayout.EAST);

        // Cartões de navegação
        JPanel grade = new JPanel(new GridLayout(3, 2, 20, 20));
        grade.setOpaque(false);

        grade.add(new CartaoMenu(
                "Gerenciar usuários",
                "Cadastre, edite, busque e exclua usuários.",
                () -> abrir(new FrameGerenciarUsuarios(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Gerenciar skins",
                "Gerencie o catálogo de skins do sistema.",
                () -> abrir(new FrameGerenciarSkins(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Gerenciar coleções",
                "Veja as coleções e as skins de cada uma.",
                () -> abrir(new FrameGerenciarColecoes(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Gerenciar avaliações",
                "Consulte e gerencie notas e comentários.",
                () -> abrir(new FrameGerenciarAvaliacoes(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Explorar skins",
                "Navegue pelas skins com imagem e adicione à coleção.",
                () -> abrir(new FrameExplorarSkins(usuarioLogado))));

        grade.add(new CartaoMenu(
                "Criar administrador",
                "Cadastre um novo usuário com perfil de administrador.",
                () -> criarAdministrador()));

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
    // CRIAR ADMINISTRADOR
    // =====================================
    private void criarAdministrador() {

        JTextField campoNome = new JTextField();
        JTextField campoEmail = new JTextField();
        JPasswordField campoSenha = new JPasswordField();

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));

        formulario.add(new JLabel("Nome:"));
        formulario.add(campoNome);

        formulario.add(new JLabel("E-mail:"));
        formulario.add(campoEmail);

        formulario.add(new JLabel("Senha:"));
        formulario.add(campoSenha);

        while (true) {

            int resultado = JOptionPane.showConfirmDialog(
                    this,
                    formulario,
                    "Novo administrador",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (resultado != JOptionPane.OK_OPTION) {
                return;
            }

            String nome = campoNome.getText().trim();
            String email = campoEmail.getText().trim();
            String senha = new String(campoSenha.getPassword());

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
                continue;
            }

            if (!email.matches(REGEX_EMAIL)) {
                JOptionPane.showMessageDialog(this, "Digite um e-mail válido.");
                continue;
            }

            int maiorId = 0;
            boolean emailEmUso = false;

            for (Usuario u : listarUsuarios()) {

                if (u.getId() > maiorId) {
                    maiorId = u.getId();
                }

                if (email.equalsIgnoreCase(u.getEmail())) {
                    emailEmUso = true;
                }
            }

            if (emailEmUso) {
                JOptionPane.showMessageDialog(this, "Já existe um usuário com esse e-mail.");
                continue;
            }

            try {

                daoUsuario.salvar(
                        new Usuario(maiorId + 1, nome, email, senha, Perfil.ADMIN));

                JOptionPane.showMessageDialog(this, "Administrador criado com sucesso!");

            } catch (PersistenceException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao criar administrador:\n" + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            return;
        }
    }

    // Se não existe nenhum usuário ainda, o DAO lança exceção: devolve vazio.
    private Usuario[] listarUsuarios() {

        try {
            return daoUsuario.carregar();
        } catch (PersistenceException e) {
            return new Usuario[0];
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
            setBorder(new EmptyBorder(22, 26, 22, 26));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel labelTitulo = new JLabel(titulo);
            labelTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
            labelTitulo.setForeground(AZUL);
            labelTitulo.setAlignmentX(LEFT_ALIGNMENT);

            JLabel labelDescricao = new JLabel(descricao);
            labelDescricao.setFont(new Font("SansSerif", Font.PLAIN, 12));
            labelDescricao.setForeground(new Color(110, 110, 125));
            labelDescricao.setAlignmentX(LEFT_ALIGNMENT);

            add(Box.createVerticalGlue());
            add(labelTitulo);
            add(Box.createVerticalStrut(8));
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
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(destacado ? new Color(236, 240, 255) : BRANCO);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.setColor(destacado ? AZUL : new Color(230, 232, 242));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrameMenuAdmin().setVisible(true));
    }
}