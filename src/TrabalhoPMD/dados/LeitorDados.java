package TrabalhoPMD.dados;

import TrabalhoPMD.modelo.Colecao;
import TrabalhoPMD.modelo.Entidade;
import TrabalhoPMD.modelo.Pergunta;
import TrabalhoPMD.modelo.Skin;
import TrabalhoPMD.modelo.Usuario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LeitorDados {
//ta certo
    private BancoDados banco;

    public LeitorDados() {
        banco = BancoDados.getInstancia();
    }

    /**
     * Carrega coleções de um arquivo TXT.
     *
     * Formato:
     *
     * ID_COLECAO;ID_USUARIO;NOME;ID_SKIN:QUANTIDADE,ID_SKIN:QUANTIDADE
     *
     * Exemplo:
     *
     * 1;1;Minhas Skins;1:1,3:2,18:1
     */
    public void carregarColecoesTxt(String arquivo) {

        EntidadeDAO<Colecao> daoColecao = banco.getDAO(Colecao.class);
        EntidadeDAO<Usuario> daoUsuario = banco.getDAO(Usuario.class);
        EntidadeDAO<Skin> daoSkin = banco.getDAO(Skin.class);

        try (BufferedReader leitor
                = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                linha = linha.trim();

                // Ignora linhas vazias e comentários
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length != 4) {

                    System.out.println(
                            "[AVISO] Linha inválida no arquivo: " + linha
                    );

                    continue;
                }

                try {

                    int idColecao = Integer.parseInt(partes[0]);
                    int idUsuario = Integer.parseInt(partes[1]);

                    String nome = partes[2];

                    // Busca o usuário pelo ID
                    Usuario usuario
                            = buscarOuNull(daoUsuario, idUsuario);

                    if (usuario == null) {

                        System.out.println(
                                "[AVISO] Usuário " + idUsuario
                                + " não encontrado."
                        );

                        continue;
                    }

                    // Evita duplicar coleções
                    if (buscarOuNull(daoColecao, idColecao) != null) {
                        continue;
                    }

                    // Cria uma nova coleção
                    Colecao colecao
                            = new Colecao(idColecao, usuario, nome);

                    String[] itens = partes[3].split(",");

                    // Recupera as skins pertencentes à coleção
                    for (String itemTexto : itens) {

                        String[] item
                                = itemTexto.trim().split(":");

                        if (item.length != 2) {
                            continue;
                        }

                        int idSkin
                                = Integer.parseInt(item[0]);

                        int quantidade
                                = Integer.parseInt(item[1]);

                        Skin skin
                                = buscarOuNull(daoSkin, idSkin);

                        if (skin != null && quantidade > 0) {

                            colecao.adicionarItem(
                                    skin,
                                    quantidade
                            );
                        }
                    }

                    // Salva a coleção no DAO
                    try {

                        daoColecao.salvar(colecao);

                        usuario.setColecao(colecao);

                    } catch (PersistenceException e) {

                        System.out.println(
                                "[AVISO] Não foi possível salvar a coleção: "
                                + e.getMessage()
                        );
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "[AVISO] Valores inválidos na linha: "
                            + linha
                    );
                }
            }

            System.out.println(
                    "[OK] Coleções carregadas de " + arquivo
            );

        } catch (IOException e) {

            System.out.println(
                    "[ERRO] Não foi possível ler " + arquivo
                    + ": " + e.getMessage()
            );
        }
    }

    /**
     * Método auxiliar para realizar buscas.
     *
     * Retorna null quando a entidade não é encontrada.
     */
    private <E extends Entidade> E buscarOuNull(EntidadeDAO<E> dao, int id) {

        try {

            return dao.buscar(id);

        } catch (PersistenceException e) {

            return null;
        }
    }

    /**
     * Carrega coleções de uma planilha CSV.
     *
     * Formato:
     *
     * ID_COLECAO;ID_USUARIO;NOME;ID_SKIN:QUANTIDADE,...
     *
     * A planilha deve ser salva como CSV.
     */
    public void carregarColecoesPlanilha(String arquivo) {

        carregarColecoesTxt(arquivo);
    }

      public List<Pergunta> carregarPerguntas(Path caminho)
            throws IOException {

        List<Pergunta> perguntas = new ArrayList<>();

        List<String> linhas = Files.readAllLines(
                caminho, StandardCharsets.UTF_8
        );

        int numeroLinha = 0;

        for (String linha : linhas) {

            numeroLinha++;

            if (linha.isBlank()) {
                continue;
            }

            String[] dados = linha.split(";");

            if (dados.length != 7) {
                throw new IOException(
                    "Formato inválido na linha " + numeroLinha
                );
            }

            String enunciado = dados[0].trim();

            Map<Character, String> alternativas =
                    new LinkedHashMap<>();

            for (int i = 1; i <= 4; i++) {

                String alternativa = dados[i].trim();

                if (alternativa.length() < 3
                        || alternativa.charAt(1) != '-') {
                    throw new IOException(
                        "Alternativa inválida na linha " + numeroLinha
                    );
                }

                char letra = Character.toUpperCase(
                        alternativa.charAt(0)
                );

                String texto = alternativa.substring(2).trim();

                alternativas.put(letra, texto);
            }

            char resposta = dados[5].trim()
                    .toUpperCase().charAt(0);

            int recompensa;

            try {
                recompensa = Integer.parseInt(dados[6].trim());
            } catch (NumberFormatException e) {
                throw new IOException(
                    "Recompensa inválida na linha " + numeroLinha, e
                );
            }

            if (!alternativas.containsKey(resposta)
                    || recompensa < 0) {
                throw new IOException(
                    "Resposta ou recompensa inválida na linha "
                    + numeroLinha
                );
            }

            Pergunta pergunta = new Pergunta(
                    enunciado,
                    alternativas,
                    resposta,
                    recompensa
            );

            perguntas.add(pergunta);
        }

        return perguntas;
    }
}
