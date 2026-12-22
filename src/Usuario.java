public class Usuario {
    int id;
    String email, nome;
    Perfil perfil;
    
    public int getId() {
        return id;
    }
    public String getEmail() {
        return email;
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
        this.email = email;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}


