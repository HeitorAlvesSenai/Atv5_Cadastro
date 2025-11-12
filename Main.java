import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // === CADASTRO DE PRODUTOS(MAIN) ===
        Scanner sc = new Scanner(System.in);
        Produto[] produtos;
        String nome;
        int quantidade;
        double preco; // produto caro

        //Usuario define a quantidade de produtos que terá
        System.out.println("Quantos produtos serão cadastrados? ");
        quantidade = sc.nextInt();
        sc.nextLine();
        produtos = new Produto[quantidade];

        //Loop para inserir os produtos ao array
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

        //Imprime as informações dos produtos
        System.out.println("--- Produtos cadastrados ---");
        for (Produto p: produtos) {
            p.imprimirInformacoes();
        }

        //Comparador para achar o produto mais caro
        if (quantidade > 0) {
            Produto maisCaro = produtos[0]; // sempre irá começar como o primeiro produto do array [0]

            for (int i = 1; i < quantidade; i++) {
                Produto produtoAtual = produtos[i]; // cria a comparação de um produto a outro começando como [1]

                //Caso 'maisCaro' seja mais barato que 'produtoAtual', ele se tornará o maisCaro
                if (produtoAtual.getPreco() > maisCaro.getPreco()) {
                    maisCaro = produtoAtual;
                }
            }

            //Imprime a informação do produto mais caro
            System.out.println("\n ==== Produto mais caro ====");
            maisCaro.imprimirInformacoes();

        } else { // Caso não exista produtos, ele diz que não tem
            System.out.println("Não há produtos cadastrados para a comparação do mais caro.");
        }
    }
}
