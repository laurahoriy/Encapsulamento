package encapsulamentoExer2.Produto;

public class Produto {
	private String nome;
	private int preco;

	// Método construtor com argumento
	public Produto(String nome, int preco) {
			this.nome = nome;
			this.preco = preco;
		}

	// Getter para o nome
	public String getNome(String Nome) {
		return nome;
	}

	// Setter para o nome
	public void setNome() {
		this.nome = nome;
	}

	// Getter para o preco
	public int getPreco(int preco) {
		return preco;
	}

	// Setter para o preco
	public void setPreco() {
		this.preco = preco;
	}

	// Exibir informações

	public void ExibirInformacoes() {
		System.out.println(nome);
		System.out.println(preco);
	}

}
