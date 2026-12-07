package TrabalhoPMD;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.dados.PersistenceException;
import TrabalhoPMD.modelo.Usuario;

public class VerUsuarios {

    public static void main(String[] args) {

        BancoDados banco = BancoDados.getInstancia();

        EntidadeDAO<Usuario> dao = banco.getDAO(Usuario.class);

        try {

            // Recupera os usuários do arquivo
            dao.recuperar();

            // Obtém todos os usuários
            Usuario[] usuarios = dao.carregar();

            System.out.println("===== USUÁRIOS CADASTRADOS =====");

            for (Usuario usuario : usuarios) {

                System.out.println("ID: " + usuario.getId());
                System.out.println("Nome: " + usuario.getNome());
                System.out.println("Email: " + usuario.getEmail());
                System.out.println("Senha: " + usuario.getSenha());
                System.out.println("Perfil: " + usuario.getPerfil());
                System.out.println("Moedas: " + usuario.getMoedas());

                System.out.println("-----------------------------");
            }

            System.out.println("Total: " + usuarios.length);

        } catch (PersistenceException e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
}