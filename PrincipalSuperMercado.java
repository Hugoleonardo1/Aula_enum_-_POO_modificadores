package Aula_enum;

public class PrincipalSuperMercado {

	public static void main(String[] args) {
		for (ProdutosEnum MercadoProdutos : ProdutosEnum.values()) {
			System.out.println(MercadoProdutos);
		}

	}

}
