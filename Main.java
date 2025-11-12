import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto[] produtos;
        String nome;
        int quantidade;
        double preco; // produto caro

        System.out.println("Quantos produtos serão cadastrados? ");
        quantidade = sc.nextInt();
        sc.nextLine();
        produtos = new Produto[quantidade];

        for (int i = 0; i < quantidade; i++) {
            System.out.println("Produto" + (i + 1) + ": ");
            System.out.println("Digite o nome do produto:");
            nome = sc.nextLine();

            System.out.println("Digite o preço do(a) " + nome + ":");
            preco = sc.nextDouble();
            sc.nextLine();

            produtos[i] = new Produto(nome, preco);
        }
        sc.close();

        System.out.println("--- Produtos cadastrados ---");
        for (Produto p: produtos) {
            p.imprimirInformacoes();
        }

        if (quantidade > 0) {
            Produto maisCaro = produtos[0];

            for (int i = 1; i < quantidade; i++) {
                Produto produtoAtual = produtos[i];

                if (produtoAtual.getPreco() > maisCaro.getPreco()) {
                    maisCaro = produtoAtual;
                }
            }
            System.out.println("\n ==== Produto mais caro ====");
            maisCaro.imprimirInformacoes();
        } else {
            System.out.println("Não há produtos cadastrados para a comparação do mais caro.");
        }
    }
}
