package TrabalhoPMD.testes;

import TrabalhoPMD.modelo.Perfil;
import TrabalhoPMD.modelo.Usuario;

import org.junit.jupiter.api.Test;
/** Testa as operações do EntidadeDAO<Usuario>. */
public class TesteUsuarioDAO extends TesteDAOBase<Usuario> { /*Utilizamos TesteDAOBase para realizar as operacoes e como TesteDAOBase tem o E extends Entidade, so passaremos
                                                                classes que sao subclasses de Entidade*/
    
    @Test
    public static void main(String[] args) throws Exception {
        
        TesteUsuarioDAO teste;
        
        teste = new TesteUsuarioDAO();
        
        teste.executar();
    }
    
    
    @Override
    protected Class<Usuario> tipoEntidade() {
        
        return Usuario.class;
        
    }

    @Override
    protected Usuario criarEntidade(int id, String valor) {
        
        return new Usuario(id, valor, valor + "@teste.com", "senha-teste", Perfil.USUARIO);
    }

    @Override
    protected String obterValor(Usuario usuario) {
        return usuario.getNome();
    }

    @Override
    protected String nomeTeste() {
        return "usuario";
    }
}
