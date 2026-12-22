import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        UsuariosCadastrados uCadastrados = new UsuariosCadastrados();
        CadastroUsuario funcao = new CadastroUsuario(uCadastrados);
        Scanner teclado = new Scanner(System.in);
        boolean ligar = true;
        int opcao = 0;

        do {
            System.out.print("""
                        ===================
                        1- Cadastrar usuarios
                        2- Vizualizar usuarios
                        3- Busca específica de usuario
                        4 - Sair
                        ===================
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
                    funcao.cadastrarUsuario(teclado);
                    break;
                case 2:
                    uCadastrados.mostrarUsuarios();
                    break;
                case 3:
                    uCadastrados.buscaEspecifica(teclado);
                    break;
                case 4:
                    ligar = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (ligar);

        teclado.close();
    }
}