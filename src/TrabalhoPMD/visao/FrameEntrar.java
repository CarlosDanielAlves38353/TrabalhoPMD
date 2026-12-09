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

public class FrameEntrar extends JFrame {

    private JTextField campoEmail;
    private JPasswordField campoSenha;

    private final Color AZUL = new Color(32, 25, 95);
    private final Color LAVANDA = new Color(201, 214, 255);
    private final Color FUNDO = new Color(246, 247, 252);
    private final Color BRANCO = Color.WHITE;

    public FrameEntrar() {

        setTitle("Skin Collection - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 640);
        setMinimumSize(new Dimension(700, 580));
        setLocationRelativeTo(null);

        construirInterface();
    }

    // =====================================
    // INTERFACE
    // =====================================
    private void construirInterface() {

        JLabel titulo = new JLabel("Entrar");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(AZUL);
        titulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Acesse a sua conta para continuar.");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 110, 125));
        subtitulo.setAlignmentX(JComponent.LEFT_ALIGNMENT);

        campoEmail = new JTextField();
        campoSenha = new JPasswordField();

        JButton botaoEntrar = criarBotao("Entrar", AZUL);
        JButton botaoVoltar = criarBotao("Voltar", new Color(115, 120, 140));

        botaoEntrar.addActionListener(e -> autenticar());
        botaoVoltar.addActionListener(e -> voltar());

        // Enter no e-mail passa para a senha; Enter na senha entra
        campoEmail.addActionListener(e -> campoSenha.requestFocusInWindow());
        campoSenha.addActionListener(e -> autenticar());
        getRootPane().setDefaultButton(botaoEntrar);

        // Cartão central
        JPanel cartao = new PainelArredondado(BRANCO, new Color(230, 232, 242));
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBorder(new EmptyBorder(32, 38, 32, 38));
        cartao.setPreferredSize(new Dimension(480, 450));

        cartao.add(titulo);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(subtitulo);
        cartao.add(Box.createVerticalStrut(26));

        adicionarCampo(cartao, "E-mail", campoEmail);
        adicionarCampo(cartao, "Senha", campoSenha);

        cartao.add(Box.createVerticalStrut(8));
        cartao.add(botaoEntrar);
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
    private void autenticar() {

        String email = campoEmail.getText().trim();
        String senha = new String(campoSenha.getPassword());

        // Campos vazios
        if (email.isEmpty() || senha.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe seu e-mail e sua senha.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        EntidadeDAO<Usuario> daoUsuario
                = BancoDados.getInstancia().getDAO(Usuario.class);

        try {

            Usuario[] usuarios;

            try {

                usuarios = daoUsuario.carregar();

            } catch (PersistenceException e) {

                if ("CARREGAR TODOS".equals(e.getOperacao())) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Nenhuma conta cadastrada. Crie uma conta primeiro.",
                            "Login",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    return;
                }

                throw e;
            }

            // Procura o usuário
            for (Usuario usuario : usuarios) {

                if (usuario.getEmail() != null
                        && usuario.getEmail().equalsIgnoreCase(email)
                        && usuario.getSenha() != null
                        && usuario.getSenha().equals(senha)) {

                    abrirMenu(usuario);
                    return;
                }
            }

            // Nenhum usuário correspondeu às credenciais
            JOptionPane.showMessageDialog(
                    this,
                    "E-mail ou senha incorretos.",
                    "Falha no login",
                    JOptionPane.ERROR_MESSAGE
            );

            campoSenha.setText("");
            campoSenha.requestFocusInWindow();

        } catch (PersistenceException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar os dados:\n" + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void abrirMenu(Usuario usuario) {

        JFrame tela = (usuario.getPerfil() == Perfil.ADMIN)
                ? new FrameMenuAdmin(usuario)
                : new FrameUsuarioMenu(usuario);

        tela.setLocationRelativeTo(null);
        tela.setVisible(true);

        this.dispose();
    }

    private void voltar() {

        FramePrincipal tela = new FramePrincipal();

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
        java.awt.EventQueue.invokeLater(() -> new FrameEntrar().setVisible(true));
    }
}