package encapsulamentoExer2.ObjetoProduto;

import encapsulamentoExer2.Produto.Produto;

public class ObjetoProduto {

	public static void main(String[] args) {
		Produto produtoTeste = new Produto("god", 14);

		produtoTeste.getNome("god");
		produtoTeste.getPreco(14);
		produtoTeste.ExibirInformacoes();

	}

}
