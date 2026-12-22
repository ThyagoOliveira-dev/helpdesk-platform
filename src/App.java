import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        UsuariosCadastrados uCadastrados = new UsuariosCadastrados();
        CadastroUsuario funcao = new CadastroUsuario(uCadastrados);

        boolean ligar = true;
        int opcao = 0;
        Scanner t = new Scanner(System.in);
        do {
            System.out.print("""
                        ===================
                        1- Cadastrar usuarios
                        2- Vizualizar usuarios
                        3- Sair
                        ===================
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
                    funcao.cadastrarUsuario(t);
                    break;
                case 2:
                    uCadastrados.mostrarUsuarios();
                    break;
                case 3:
                    ligar = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (ligar);

        t.close();
    }
}