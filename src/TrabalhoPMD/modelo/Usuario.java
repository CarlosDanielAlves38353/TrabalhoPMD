package TrabalhoPMD.modelo;

public class Usuario extends Entidade {
    private String nome;
    private String email;
    private String senha;
    private Perfil perfil;
    private Colecao colecao;
    protected int moedas;

    private static final long serialVersionUID = 5917858977802395297L;

    public Usuario(int id) {
        super(id);
        this.perfil = Perfil.USUARIO;
    }

    public Usuario(int id, String nome, String email, String senha) {
        super(id);
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = Perfil.USUARIO;
        this.moedas = 0;
    }

    public Usuario(int id, String nome, String email, String senha, Perfil perfil) {
        super(id);
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.moedas = 0;
    }

    public int getMoedas() {
        return moedas;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarMoedas(int quantidade) {
        if (quantidade > 0) {
            moedas += quantidade;
        }
    }

    public boolean gastarMoedas(int quantidade) {

        if (quantidade <= 0 || moedas < quantidade) {
            return false;
        }

        moedas -= quantidade;
        return true;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Colecao getColecao() {
        return colecao;
    }

    public void setColecao(Colecao colecao) {
        this.colecao = colecao;
    }

    @Override
    public String toString() {
        return "\n"
                + "╔══════════════════════════════════════╗\n"
                + "║              USUÁRIO                 ║\n"
                + "╠══════════════════════════════════════╣\n"
                + "║ ID:       " + getId() + "\n"
                + "║ Nome:     " + nome + "\n"
                + "║ E-mail:   " + email + "\n"
                + "║ Perfil:   " + perfil + "\n"
                + "╚══════════════════════════════════════╝";
    }
}