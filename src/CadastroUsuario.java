import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroUsuario {
    List<Usuario> usuariosCadastrados = new ArrayList<>();
    int id = 0;

    public void cadastrarUsuario(Scanner t) {
        Usuario novoUsuario = new Usuario();
        int opcao;
        if (id == 0) {
            novoUsuario.setId(id);
        } else {
            novoUsuario.setId(id);
        }
        System.out.println("Informe o nome do usuario: ");
        novoUsuario.setNome(t.nextLine().trim());
        if (novoUsuario.getNome() == null || novoUsuario.getNome() == "") {
            System.out.println("O nome não pode ficar vazio!");
            cadastrarUsuario(t);
        }

        System.out.println("Informe o email do usuario: ");
        novoUsuario.setEmail(t.nextLine());
        if (!novoUsuario.getEmail().contains("@") || !novoUsuario.getEmail().contains(".")) {
            System.out.println("Formato de email incorreto!");
            cadastrarUsuario(t);
        } else {
            for (Usuario usuario : usuariosCadastrados) {
                if (usuario.getEmail().equals(novoUsuario.getEmail())) {
                    System.out.println("Email já registrado!");
                    cadastrarUsuario(t);
                }
            }
        }

        System.out.print("""
                    Informe o seu tipo de perfil:
                    1- ADMINISTRADOR
                    2- ATENDENTE
                    3- SOLICITANTE
                """);
        opcao = Integer.parseInt(t.nextLine());

        switch (opcao) {
            case 1:
                novoUsuario.setPerfil(Perfil.ADMINISTRADOR);
                break;

            case 2:
                novoUsuario.setPerfil(Perfil.ATENDENTE);
                break;

            case 3:
                novoUsuario.setPerfil(Perfil.SOLICITANTE);
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
        usuariosCadastrados.add(novoUsuario);
        id++;
    }

    public void mostrarUsuarios() {
        if (usuariosCadastrados.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado!");
        } else {
            for (Usuario usuario : usuariosCadastrados) {
                System.out.printf("""
                            ID: %d
                            Nome: %s
                            Email: %s
                            Perfil: %s
                        """,
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getEmail(),
                        usuario.getPerfil());
            }

        }

    }

}