package onedigitalinnovation.gof;

/**
 
 singleton
 
 */

public class Produto{
	
	private Produto() {}
	
	private static Produto instanciaProduto = new Produto();
	
	public static synchronized Produto obterInstancia() {
		return instanciaProduto;
	}
}