package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Perfil;
import TrabalhoPMD.modelo.Usuario;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;

import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class FrameCadastro extends JFrame {

    /**
     * Quem estava logado quando abriu esta tela (menu do usuário), ou null
     * quando veio da tela inicial. Serve para o "Voltar" levar ao lugar certo.
     */
    private final Usuario usuarioOrigem;

    private JTextField campoNome;
    private JTextField campoEmail;
    private JPasswordField campoSenha;
    private JPasswordField campoConfirmar;

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    private static final String REGEX_EMAIL = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

    public FrameCadastro() {
        this(null);
    }

    public FrameCadastro(Usuario usuarioOrigem) {

        this.usuarioOrigem = usuarioOrigem;

        setTitle("Skin Collection - Cadastro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 720);
        setMinimumSize(new Dimension(700, 660));
        setLocationRelativeTo(null);

        construirInterface();
    }

    // =====================================
    // INTERFACE
    // =====================================
    private void construirInterface() {

        boolean novoUsuario = usuarioOrigem != null;

        JLabel titulo = new JLabel(novoUsuario ? "Novo usuário" : "Criar conta");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(AZUL);
        titulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel(novoUsuario
                ? "Cadastre um novo usuário no sistema."
                : "Preencha os dados para criar a sua conta.");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 110, 125));
        subtitulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        campoNome = new JTextField();
        campoEmail = new JTextField();
        campoSenha = new JPasswordField();
        campoConfirmar = new JPasswordField();

        JButton botaoCriar = criarBotao(novoUsuario ? "Cadastrar" : "Criar conta", AZUL);
        JButton botaoVoltar = criarBotao("Voltar", new Color(115, 120, 140));

        botaoCriar.addActionListener(e -> cadastrarUsuario());
        botaoVoltar.addActionListener(e -> voltar());

        // Enter no último campo também cadastra
        campoConfirmar.addActionListener(e -> cadastrarUsuario());
        getRootPane().setDefaultButton(botaoCriar);

        // Cartão central
        JPanel cartao = new PainelArredondado(BRANCO, new Color(230, 232, 242));
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBorder(new EmptyBorder(32, 38, 32, 38));
        cartao.setPreferredSize(new Dimension(480, 610));

        cartao.add(titulo);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(subtitulo);
        cartao.add(Box.createVerticalStrut(26));

        adicionarCampo(cartao, "Nome", campoNome);
        adicionarCampo(cartao, "E-mail", campoEmail);
        adicionarCampo(cartao, "Senha", campoSenha);
        adicionarCampo(cartao, "Confirmar senha", campoConfirmar);

        cartao.add(Box.createVerticalStrut(8));
        cartao.add(botaoCriar);
        cartao.add(Box.createVerticalStrut(10));
        cartao.add(botaoVoltar);

        // Centraliza o cartão na janela
        JPanel fundo = new JPanel(new GridBagLayout());
        fundo.setBackground(FUNDO);
        fundo.add(cartao);

        setContentPane(fundo);
    }

    private void adicionarCampo(JPanel cartao, String rotulo, JComponent campo) {

        JLabel label = new JLabel(rotulo);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(AZUL);
        label.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        campo.setPreferredSize(new Dimension(100, 40));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 222, 235)),
                new EmptyBorder(5, 10, 5, 10)));

        cartao.add(label);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(campo);
        cartao.add(Box.createVerticalStrut(16));
    }

    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("SansSerif", Font.BOLD, 13));
        botao.setForeground(BRANCO);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(10, 16, 10, 16));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        botao.setPreferredSize(new Dimension(100, 44));
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        return botao;
    }

    // =====================================
    // OPERAÇÕES
    // =====================================
    private void cadastrarUsuario() {

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String senha = new String(campoSenha.getPassword());
        String confirmacao = new String(campoConfirmar.getPassword());

        // Campos vazios
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || confirmacao.isEmpty()) {
            avisar("Preencha todos os campos.");
            return;
        }

        // Formato básico do e-mail
        if (!email.matches(REGEX_EMAIL)) {
            avisar("Digite um e-mail válido.");
            return;
        }

        // Senha e confirmação iguais
        if (!senha.equals(confirmacao)) {
            avisar("A senha e a confirmação não são iguais.");
            return;
        }

        EntidadeDAO<Usuario> daoUsuario
                = BancoDados.getInstancia().getDAO(Usuario.class);

        try {

            Usuario[] usuarios;

            try {

                usuarios = daoUsuario.carregar();

            } catch (PersistenceException e) {

                // Conjunto vazio significa que ainda não existem usuários.
                if ("CARREGAR TODOS".equals(e.getOperacao())) {
                    usuarios = new Usuario[0];
                } else {
                    throw e;
                }
            }

            int maiorId = 0;
            boolean existeAdmin = false;

            // Verifica e-mail duplicado e identifica administradores
            for (Usuario u : usuarios) {

                if (u.getEmail() != null && u.getEmail().equalsIgnoreCase(email)) {
                    avisar("Este e-mail já está cadastrado.");
                    return;
                }

                if (u.getId() > maiorId) {
                    maiorId = u.getId();
                }

                if (u.getPerfil() == Perfil.ADMIN) {
                    existeAdmin = true;
                }
            }

            // O primeiro usuário do sistema será administrador.
            Perfil perfil = existeAdmin ? Perfil.USUARIO : Perfil.ADMIN;

            Usuario novo = new Usuario(maiorId + 1, nome, email, senha, perfil);

            daoUsuario.salvar(novo);

            JOptionPane.showMessageDialog(
                    this,
                    "Conta criada com sucesso!\n"
                    + "ID: " + novo.getId() + "\n"
                    + "Perfil: " + perfil,
                    "Cadastro realizado",
                    JOptionPane.INFORMATION_MESSAGE
            );

            voltar();

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar o usuário:\n" + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void avisar(String mensagem) {

        JOptionPane.showMessageDialog(
                this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    private void voltar() {

        JFrame tela = (usuarioOrigem != null)
                ? new FrameUsuarioMenu(usuarioOrigem)
                : new FramePrincipal();

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);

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
        java.awt.EventQueue.invokeLater(() -> new FrameCadastro().setVisible(true));
    }
}