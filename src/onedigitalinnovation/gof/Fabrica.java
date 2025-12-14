package onedigitalinnovation.gof;

public class Fabrica {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Produto prod_1, prod_2, prod_3;
		
		prod_2 = Produto.obterInstancia();
		
		prod_3 = Produto.obterInstancia();
		
		// prod_1 = new Produto(); //  dará erro.
		
		if (prod_2 == prod_3) {
			
			System.out.println("prod_2 e prod_3 iguais");
		}

	}

}
