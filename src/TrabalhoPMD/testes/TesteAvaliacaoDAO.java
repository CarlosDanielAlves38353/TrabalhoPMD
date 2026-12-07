package TrabalhoPMD.testes;

import TrabalhoPMD.modelo.Avaliacao;
import TrabalhoPMD.modelo.Skin;
import TrabalhoPMD.modelo.Usuario;

import org.junit.jupiter.api.Test;

/** Testa as operações do EntidadeDAO<Avaliacao>. */
public class TesteAvaliacaoDAO extends TesteDAOBase<Avaliacao> {

    @Test
    public static void main(String[] args) throws Exception {
        new TesteAvaliacaoDAO().executar();
    }

    @Test
    @Override
    protected Class<Avaliacao> tipoEntidade() {
        return Avaliacao.class;
    }

    @Test
    @Override
    protected Avaliacao criarEntidade(int id, String valor) {
        Usuario usuario = new Usuario(1, "Usuario de teste",
                "usuario@teste.com", "senha-teste");
        Skin skin = new Skin(1, "Skin de teste", "Valorant", "Premium", usuario);
        return new Avaliacao(id, usuario, skin, 8, valor);
    }

    @Test
    @Override
    protected String obterValor(Avaliacao avaliacao) {
        return avaliacao.getComentario();
    }

    @Test
    @Override
    protected String nomeTeste() {
        return "avaliacao";
    }
}
