import java.util.Scanner;

public class Pizzaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cardapio cardapio = carregarCardapioDemo();

        System.out.println("Bem-vindo à Pizzaria!\nCadastre o cliente para iniciar o pedido.");
        System.out.print("CPF: ");
        String cpf = lerLinhaNaoVazia(sc);
        System.out.print("Nome: ");
        String nome = lerLinhaNaoVazia(sc);
        System.out.print("Telefone: ");
        String tel = lerLinhaNaoVazia(sc);

        Pedido pedido = new Pedido(new Cliente(cpf, nome, tel));

        boolean executando = true;
        while (executando) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ver cardápio");
            System.out.println("2. Adicionar item ao pedido (por ID)");
            System.out.println("3. Ver resumo do pedido");
            System.out.println("4. Finalizar e sair");
            System.out.print("Escolha: ");

            int opcao = lerInt(sc, 1, 4);
            switch (opcao) {
                case 1 -> cardapio.listarCardapio();
                case 2 -> {
                    cardapio.listarCardapio();
                    System.out.print("Digite o ID da pizza: ");
                    int id = lerInt(sc);
                    System.out.print("Quantidade: ");
                    int qtd = lerInt(sc, 1, 100);
                    boolean ok = pedido.adicionarItem(cardapio, id, qtd);
                    if (!ok) System.out.println("ID inválido. Tente novamente.");
                    else System.out.println("Item adicionado!");
                }
                case 3 -> pedido.imprimirResumo();
                case 4 -> {
                    pedido.imprimirResumo();
                    System.out.println("Obrigado e até a próxima!");
                    executando = false;
                }
            }
        }
        sc.close();
    }

    private static Cardapio carregarCardapioDemo() {
        Cardapio c = new Cardapio();
        c.adicionarPizza(new Pizza(1, "Pepperoni", 29.0, "Queijo, orégano, molho e pepperoni"));
        c.adicionarPizza(new Pizza(2, "Calabresa", 21.0, "Queijo, orégano, molho, calabresa e cebola"));
        c.adicionarPizza(new Pizza(3, "Mussarela", 22.0, "Queijo e molho de tomate"));
        return c;
    }

    private static String lerLinhaNaoVazia(Scanner sc) {
        String s;
        do { s = sc.nextLine().trim(); } while (s.isEmpty());
        return s;
    }

    private static int lerInt(Scanner sc) {
        while (!sc.hasNextInt()) { sc.next(); System.out.print("(número inválido) Digite novamente: "); }
        int v = sc.nextInt(); sc.nextLine();
        return v;
    }

    private static int lerInt(Scanner sc, int min, int max) {
        int v;
        while (true) {
            v = lerInt(sc);
            if (v >= min && v <= max) return v;
            System.out.print("(fora do intervalo) Digite entre " + min + " e " + max + ": ");
        }
    }
}
