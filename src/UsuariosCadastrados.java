import java.util.ArrayList;
import java.util.List;

public class UsuariosCadastrados {
    private List<Usuario> usuariosCadastrados = new ArrayList<>();    

    public List<Usuario> getUsuariosCadastrados() {
        return usuariosCadastrados;
    }

    public void setUsuariosCadastrados(List<Usuario> usuariosCadastrados) {
        this.usuariosCadastrados = usuariosCadastrados;
    }

    public void adicionarUsuario(Usuario usuario){
        usuariosCadastrados.add(usuario);
    }

    public void mostrarUsuarios(){
        if(getUsuariosCadastrados().isEmpty()){
            System.out.println("Nenhum usuario cadastrado!");
        }
        for(Usuario usuario : usuariosCadastrados){
                            System.out.printf("""
                            ID: %d
                            Nome: %s
                            Email: %s
                            Perfil: %s
                            Ativo: %b
                        """,
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getEmail(),
                        usuario.getPerfil(),
                        usuario.isAtivo());

        }
    }
    
}

