package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Colecao;
import TrabalhoPMD.modelo.Skin;
import TrabalhoPMD.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class FrameExplorarSkins extends JFrame {

    private Usuario usuarioLogado;

    private final EntidadeDAO<Skin> daoSkin
            = BancoDados.getInstancia().getDAO(Skin.class);

    private final EntidadeDAO<Colecao> daoColecao
            = BancoDados.getInstancia().getDAO(Colecao.class);

    private JPanel painelPrincipal;

    public FrameExplorarSkins(Usuario usuario) {

        this.usuarioLogado = usuario;

        setTitle("Skin Collection - Explorar Skins");
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        construirInterface();
        carregarSkins();
    }

    public FrameExplorarSkins() {
        this(null);
    }

    private void construirInterface() {

        JPanel fundo = new JPanel(new BorderLayout());
        fundo.setBackground(new Color(201, 214, 255));

        JLabel titulo = new JLabel("Explorar Skins", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        fundo.add(titulo, BorderLayout.NORTH);

        painelPrincipal = new JPanel(new GridLayout(0, 3, 20, 20));
        painelPrincipal.setBackground(new Color(201, 214, 255));
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scroll = new JScrollPane(painelPrincipal);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        fundo.add(scroll, BorderLayout.CENTER);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 14));
        btnVoltar.addActionListener(e -> {
            if (usuarioLogado != null
                    && usuarioLogado.getPerfil() == TrabalhoPMD.modelo.Perfil.ADMIN) {
                new FrameMenuAdmin(usuarioLogado).setVisible(true);
            } else {
                new FrameUsuarioMenu(usuarioLogado).setVisible(true);
            }
            this.dispose();
        });

        JPanel painelSul = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelSul.setOpaque(false);
        painelSul.setBorder(new EmptyBorder(10, 20, 10, 20));
        painelSul.add(btnVoltar);
        fundo.add(painelSul, BorderLayout.SOUTH);

        setContentPane(fundo);
    }

    private void carregarSkins() {

        painelPrincipal.removeAll();
        painelPrincipal.revalidate();
        painelPrincipal.repaint();

        new Thread(() -> {
            try {
                Skin[] skins = daoSkin.carregar();

                for (Skin skin : skins) {

                    JPanel card = new JPanel(new BorderLayout(5, 5));
                    card.setBackground(Color.WHITE);
                    card.setBorder(BorderFactory.createLineBorder(
                            new Color(220, 220, 220), 1));

                    JLabel labelImagem = new JLabel(
                            "Carregando...", SwingConstants.CENTER);
                    labelImagem.setPreferredSize(new Dimension(250, 150));
                    labelImagem.setBackground(new Color(240, 240, 240));
                    labelImagem.setOpaque(true);

                    if (skin.getImagemUrl() != null
                            && !skin.getImagemUrl().trim().isEmpty()) {

                        new Thread(() -> {
                            try {
                                URL url = new URL(skin.getImagemUrl());
                                ImageIcon originalIcon = new ImageIcon(url);
                                Image imagemRedimensionada = originalIcon.getImage()
                                        .getScaledInstance(
                                                250, 150, Image.SCALE_SMOOTH);

                                SwingUtilities.invokeLater(() -> {
                                    labelImagem.setIcon(
                                            new ImageIcon(imagemRedimensionada));
                                    labelImagem.setText("");
                                });

                            } catch (Exception ex) {
                                SwingUtilities.invokeLater(() ->
                                        labelImagem.setText("Sem imagem"));
                            }
                        }).start();

                    } else {
                        labelImagem.setText("Sem imagem");
                    }

                    JPanel infoPanel = new JPanel(new GridLayout(0, 1, 0, 2));
                    infoPanel.setBackground(Color.WHITE);
                    infoPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

                    JLabel lblNome = new JLabel(skin.getNome());
                    lblNome.setFont(new Font("Arial", Font.BOLD, 16));
                    lblNome.setForeground(new Color(32, 25, 95));

                    JLabel lblJogo = new JLabel("Jogo: " + skin.getJogo());
                    lblJogo.setFont(new Font("Arial", Font.PLAIN, 12));
                    lblJogo.setForeground(Color.GRAY);

                    JLabel lblRaridade = new JLabel(
                            "Raridade: " + skin.getRaridade());
                    lblRaridade.setFont(new Font("Arial", Font.PLAIN, 12));
                    lblRaridade.setForeground(Color.GRAY);

                    infoPanel.add(lblNome);
                    infoPanel.add(lblJogo);
                    infoPanel.add(lblRaridade);

                    JButton btnAdicionar = new JButton("Adicionar à Coleção");
                    btnAdicionar.setBackground(new Color(32, 25, 95));
                    btnAdicionar.setForeground(Color.WHITE);
                    btnAdicionar.setFont(new Font("Arial", Font.BOLD, 12));
                    btnAdicionar.setFocusPainted(false);
                    btnAdicionar.addActionListener(e -> adicionarSkin(skin));

                    card.add(labelImagem, BorderLayout.NORTH);
                    card.add(infoPanel, BorderLayout.CENTER);
                    card.add(btnAdicionar, BorderLayout.SOUTH);

                    SwingUtilities.invokeLater(() -> {
                        painelPrincipal.add(card);
                        painelPrincipal.revalidate();
                        painelPrincipal.repaint();
                    });
                }

            } catch (PersistenceException e) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível carregar as skins:\n" + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                ));
            }
        }).start();
    }

    // Carrega somente as coleções que pertencem ao usuário logado.
    private Colecao[] carregarColecoesDoUsuario() throws PersistenceException {

        Colecao[] todas;

        try {
            todas = daoColecao.carregar();
        } catch (PersistenceException e) {

            // O DAO informa essa operação quando ainda não há coleções.
            if ("CARREGAR TODOS".equals(e.getOperacao())) {
                return new Colecao[0];
            }

            throw e;
        }

        List<Colecao> minhasColecoes = new ArrayList<>();

        for (Colecao colecao : todas) {

            if (colecao == null || colecao.getUsuario() == null) {
                continue;
            }

            if (colecao.getUsuario().getId() == usuarioLogado.getId()) {
                minhasColecoes.add(colecao);
            }
        }

        return minhasColecoes.toArray(new Colecao[0]);
    }

    private void adicionarSkin(Skin skin) {

        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Você precisa estar logado para adicionar skins.",
                    "Usuário não identificado",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            Colecao[] minhasColecoes = carregarColecoesDoUsuario();

            if (minhasColecoes.length == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Você ainda não possui coleções.\n"
                        + "Volte ao menu e crie uma coleção antes de adicionar skins.",
                        "Nenhuma coleção encontrada",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            JComboBox<OpcaoColecao> seletor = new JComboBox<>();

            for (Colecao colecao : minhasColecoes) {
                seletor.addItem(new OpcaoColecao(colecao));
            }

            seletor.setFont(new Font("Arial", Font.PLAIN, 13));
            seletor.setPreferredSize(new Dimension(320, 30));

            JPanel painelSelecao = new JPanel(new BorderLayout(8, 8));
            painelSelecao.add(new JLabel(
                    "Em qual coleção deseja adicionar esta skin?"),
                    BorderLayout.NORTH);
            painelSelecao.add(seletor, BorderLayout.CENTER);

            int resposta = JOptionPane.showConfirmDialog(
                    this,
                    painelSelecao,
                    "Selecionar coleção",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (resposta != JOptionPane.OK_OPTION) {
                return;
            }

            OpcaoColecao opcaoSelecionada =
                    (OpcaoColecao) seletor.getSelectedItem();

            if (opcaoSelecionada == null) {
                return;
            }

            // Busca novamente a coleção pelo ID para trabalhar com o objeto do DAO.
            Colecao colecaoSelecionada = daoColecao.buscar(
                    opcaoSelecionada.getColecao().getId());

            // Confere novamente o proprietário antes de alterar a coleção.
            if (colecaoSelecionada.getUsuario() == null
                    || colecaoSelecionada.getUsuario().getId()
                    != usuarioLogado.getId()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Essa coleção não pertence à sua conta.",
                        "Operação não permitida",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            colecaoSelecionada.adicionarItem(skin, 1);
            daoColecao.atualizar(colecaoSelecionada);
            daoColecao.persistir();

            JOptionPane.showMessageDialog(
                    this,
                    "\"" + skin.getNome() + "\" foi adicionada à coleção \""
                    + colecaoSelecionada.getNome() + "\"!",
                    "Skin adicionada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (PersistenceException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao adicionar skin: " + e.getMessage(),
                    "Erro de persistência",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Representa uma opção do seletor sem depender do toString de Colecao.
    private static class OpcaoColecao {

        private final Colecao colecao;

        public OpcaoColecao(Colecao colecao) {
            this.colecao = colecao;
        }

        public Colecao getColecao() {
            return colecao;
        }

        @Override
        public String toString() {
            return colecao.getNome() + " (ID: " + colecao.getId() + ")";
        }
    }
}
