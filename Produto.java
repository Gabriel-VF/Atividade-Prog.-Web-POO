public class Produto {
	String nome;
	double preco;
	int quantidade;

	public double precoTotal() {
		return preco * quantidade;
	}

	public void mostrar() {
		System.out.printf("Nome: %s\nPreco: %s\nQuantidade: %s\n", nome, preco, quantidade);
	}

	public Produto(String nome, double preco, int quantidade) {
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}
}