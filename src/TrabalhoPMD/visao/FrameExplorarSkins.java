package TrabalhoPMD.visao;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Skin;
import TrabalhoPMD.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

public class FrameExplorarSkins extends JFrame {

    private Usuario usuarioLogado;
    private final EntidadeDAO<Skin> daoSkin = BancoDados.getInstancia().getDAO(Skin.class);
    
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
            if (usuarioLogado != null && usuarioLogado.getPerfil() == TrabalhoPMD.modelo.Perfil.ADMIN) {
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
  
        new Thread(() -> {
            try {
                Skin[] skins = daoSkin.carregar();
            
                for (Skin skin : skins) {
                    JPanel card = new JPanel(new BorderLayout(5, 5));
                    card.setBackground(Color.WHITE);
                    card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
                    JLabel labelImagem = new JLabel("Carregando...", SwingConstants.CENTER);
                    labelImagem.setPreferredSize(new Dimension(250, 150));
                    labelImagem.setBackground(new Color(240, 240, 240));
                    labelImagem.setOpaque(true);
                
                    if (skin.getImagemUrl() != null && !skin.getImagemUrl().isEmpty()) {
                        new Thread(() -> {
                            try {
                                URL url = new URL(skin.getImagemUrl());
                                ImageIcon originalIcon = new ImageIcon(url);
                                Image imagemRedimensionada = originalIcon.getImage().getScaledInstance(250, 150, Image.SCALE_SMOOTH);
                                labelImagem.setIcon(new ImageIcon(imagemRedimensionada));
                                labelImagem.setText(""); 
                            } catch (Exception ex) {
                                labelImagem.setText("Sem imagem");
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
                JLabel lblRaridade = new JLabel("Raridade: " + skin.getRaridade());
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
                
                javax.swing.SwingUtilities.invokeLater(() -> {
                    painelPrincipal.add(card);
                    painelPrincipal.revalidate();
                    painelPrincipal.repaint();
                });
            }
        } catch (PersistenceException e) {
            // P/ dar erro
        }
    }).start();
}

    private void adicionarSkin(Skin skin) {
        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(this, "Você precisa estar logado para adicionar skins.");
            return;
        }
        
        if (usuarioLogado.getColecao() == null) {
            JOptionPane.showMessageDialog(this, "Você ainda não tem uma coleção. Vá até a tela de Coleções para criar uma.");
        return;
        }
        
        try {
            usuarioLogado.getColecao().adicionarItem(skin, 1);
            BancoDados.getInstancia().getDAO(Usuario.class).atualizar(usuarioLogado);
            BancoDados.getInstancia().getDAO(Usuario.class).persistir();
            
            JOptionPane.showMessageDialog(this, "\"" + skin.getNome() + "\" adicionada à sua coleção!");
            
        } catch (PersistenceException e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar skin: " + e.getMessage());
        }
    }
}
