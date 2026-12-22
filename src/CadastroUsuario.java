import java.util.Scanner;

public class CadastroUsuario {
    private UsuariosCadastrados uCadastrados;
    private int id;

    public CadastroUsuario(UsuariosCadastrados uCadastrados) {
        this.uCadastrados = uCadastrados;
    }

    public void cadastrarUsuario(Scanner t) {
        Usuario novoUsuario = new Usuario();
        int opcao;
        ++id;
        novoUsuario.setId(id);
        novoUsuario.setAtivo(true);

        while (true) {
            System.out.println("Informe o nome do usuario: ");
            try {
                novoUsuario.setNome(t.nextLine().trim());
                break;
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        while (true) {
            System.out.println("Informe o email do usuario: ");
            do {
                try {
                    novoUsuario.setEmail(t.nextLine().trim());
                    for (Usuario usuario : uCadastrados.getUsuariosCadastrados()) {
                        if (usuario.getEmail().equalsIgnoreCase(novoUsuario.getEmail().trim())) {
                            throw new IllegalArgumentException("Email já registrado!");
                        }
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Erro " + e.getMessage() + " Informe o email novamente: ");
                }
            } while (true);
            break;
        }

        do {
            System.out.print("""
                        Informe o seu tipo de perfil:
                        1- ADMINISTRADOR
                        2- ATENDENTE
                        3- SOLICITANTE
                    """);
            do {
                try {
                    opcao = Integer.parseInt(t.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Erro! Insira apenas numeros inteiros");
                }

            } while (true);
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
        } while (opcao < 1 || opcao > 3);
        uCadastrados.adicionarUsuario(novoUsuario);

    }

}