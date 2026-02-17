import Service.ClienteService;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        ClienteService service = new ClienteService();
        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE CLIENTES ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("Email: ");
                    String email = scanner.nextLine();
                    service.adicionarCliente(nome, email);
                    break;

                case 2:
                    service.listarClientes();
                    break;

                case 3:
                    System.out.println("ID do cliente: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Novo nome: ");
                    String novoNome = scanner.nextLine();
                    System.out.println("Novo email: ");
                    String novoEmail = scanner.nextLine();
                    service.atualizarCliente(idAtualizar, novoNome, novoEmail);
                    break;

                case 4:
                    System.out.println("Id do cliente: ");
                    int idRemover = scanner.nextInt();
                    service.removerCliente(idRemover);
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
