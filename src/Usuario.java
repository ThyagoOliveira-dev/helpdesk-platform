public class Usuario {
    private int id;
    private String email, nome;
    private Perfil perfil;
    private boolean ativo;

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email não pode ser vazio!");
        } else if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Formato de email incorreto!");
        } else {
            this.email = email;
        }
    }

    public void setNome(String nome) {
        if (nome.isBlank()) {            
            throw new IllegalArgumentException("O nome não pode ficar vazio!");
        } else {
            this.nome = nome;
        }

    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
