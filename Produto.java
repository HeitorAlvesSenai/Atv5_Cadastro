public class Produto{
    // === CADASTRO DE PRODUTOS(PRODUTO) ===
    String nome;
    double preco;

    //Criação do construtor
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    //Criação dos getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    //Criação dos setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    // Método para inprimir informações do nome e preço do produto
    public void imprimirInformacoes() {
        System.out.println("Nome: " + nome + ". Preço: " + preco + ".");
    }
}