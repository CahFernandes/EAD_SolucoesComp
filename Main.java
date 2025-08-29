import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GerenciadorEventos gerenciador = new GerenciadorEventos();
        int opcao;

        gerenciador.notificarEventosProximos();

        do {
            System.out.println("\n===== SISTEMA DE EVENTOS DA CIDADE =====");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Buscar eventos por categoria");
            System.out.println("4 - Listar próximos eventos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();
                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();
                    System.out.print("Data (dd/MM/yyyy HH:mm): ");
                    String dataStr = sc.nextLine();

                    try {
                        Date data = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").parse(dataStr);
                        Evento e = new Evento(nome, endereco, descricao, categoria, data);
                        gerenciador.adicionarEvento(e);
                    } catch (Exception ex) {
                        System.out.println("Erro ao cadastrar data. Use o formato correto.");
                    }
                    break;
                case 2:
                    gerenciador.listarEventos();
                    break;
                case 3:
                    System.out.print("Digite a categoria: ");
                    String cat = sc.nextLine();
                    gerenciador.buscarPorCategoria(cat);
                    break;
                case 4:
                    gerenciador.notificarEventosProximos();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
