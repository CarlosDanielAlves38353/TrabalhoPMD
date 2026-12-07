package TrabalhoPMD.servico;

import TrabalhoPMD.dados.BancoDados;
import TrabalhoPMD.dados.EntidadeDAO;
import TrabalhoPMD.modelo.Skin;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class TesteImportadorCS2 {
    public static void main(String[] args) {
        try {
            BancoDados banco = BancoDados.getInstancia();
            banco.recuperarTodos();
            
            EntidadeDAO<Skin> daoSkin = banco.getDAO(Skin.class);
            
            ServicoCS2 servico = new ServicoCS2();
            JsonArray skinsAPI = servico.buscarSkins();
            
            System.out.println("Baixando " + skinsAPI.size() + " skins...");
            
            int id = 1;
            int salvos = 0;
            
            for (int i = 0; i < skinsAPI.size(); i++) {
                JsonObject skinJson = skinsAPI.get(i).getAsJsonObject();
                
                String nome = skinJson.get("name").getAsString();
                String imagem = skinJson.has("image") ? skinJson.get("image").getAsString() : null;
                
                Skin novaSkin = new Skin(id, nome, "CS2", "Comum", null, imagem);
                
                try {
                    daoSkin.salvar(novaSkin);
                    salvos++;
                } catch (Exception e) {
                    // se a skin ja existe
                }
                id++;
            }
            
            daoSkin.persistir();
            System.out.println("Sucesso! " + salvos + " skins salvas no banco.");
            
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}