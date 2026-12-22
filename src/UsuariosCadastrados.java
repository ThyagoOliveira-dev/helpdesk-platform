import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UsuariosCadastrados {
    private List<Usuario> usuariosCadastrados = new ArrayList<>();

    public List<Usuario> getUsuariosCadastrados() {
        return usuariosCadastrados;
    }

    public void setUsuariosCadastrados(List<Usuario> usuariosCadastrados) {
        this.usuariosCadastrados = usuariosCadastrados;
    }

    public void adicionarUsuario(Usuario usuario) {
        usuariosCadastrados.add(usuario);
    }

    public void mostrarUsuarios() {
        if (getUsuariosCadastrados().isEmpty()) {
            System.out.println("Nenhum usuario cadastrado!");
        }
        for (Usuario usuario : usuariosCadastrados) {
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

    public void buscaEspecifica(Scanner teclado) {
        int opcao;

        do {
            System.out.print("""
                    ======================
                    Qual tipo de busca?
                    1- Por ID
                    2- Por Email
                    ======================
                    """);
            do {
                try {
                    opcao = Integer.parseInt(teclado.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Erro! Insira apenas numeros inteiros");
                }

            } while (true);
            switch (opcao) {
                case 1:
                    System.out.println("Qual o ID?");
                    int id;
                    do {
                        try {
                            id = Integer.parseInt(teclado.nextLine());
                            break;
                        } catch (Exception e) {
                            System.out.println("Insira apenas números!");
                        }
                    } while (true);

                    for (int i = 0; i < usuariosCadastrados.size(); i++) {
                        if (usuariosCadastrados.get(i).getId() == id) {

                            System.out.printf("""
                                    Nome: %s
                                    Email: %s
                                    Perfil: %s

                                    """,
                                    getUsuariosCadastrados().get(i).getNome(),
                                    getUsuariosCadastrados().get(i).getEmail(),
                                    getUsuariosCadastrados().get(i).getPerfil());

                            break;
                        }
                    }

                    break;

                case 2:
                    String email = "";

                    do {
                        System.out.println("Qual o email?");
                        do {
                            try {
                                email = Validator.validarEmail(teclado.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                            }

                        } while (true);

                        boolean encontrou = false;

                        for (int i = 0; i < usuariosCadastrados.size(); i++) {
                            if (usuariosCadastrados.get(i).getEmail().contentEquals(String.valueOf(email))) {
                                System.out.printf("""
                                        Nome: %s
                                        Email: %s
                                        Perfil: %s

                                        """,
                                        getUsuariosCadastrados().get(i).getNome(),
                                        getUsuariosCadastrados().get(i).getEmail(),
                                        getUsuariosCadastrados().get(i).getPerfil());
                                encontrou = true;
                                break;
                            }
                        }

                        if (encontrou) {
                            break;
                        } else {
                            System.out.println("Email não encontrado!");
                        }
                    } while (true);

                    break;
                default:
                    break;
            }

        } while (opcao < 1 || opcao > 2);
    }
}
