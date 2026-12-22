import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        CadastroUsuario n = new CadastroUsuario();

        boolean ligar = true;
        int opcao;
        Scanner t = new Scanner(System.in);
        do {            
            System.out.print("""
                        ===================
                        1- Cadastrar usuarios
                        2- Vizualizar usuarios
                        3- Sair
                        ===================
                    """);
            opcao = Integer.parseInt(t.nextLine());

            switch (opcao) {
                case 1:
                    n.cadastrarUsuario(t);
                    break;
                case 2:
                    n.mostrarUsuarios();
                    break;
                case 3:
                    ligar = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            System.out.flush();

        } while (ligar);

        t.close();
    }
}