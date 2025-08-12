package pgDIoBanco;

public class MinhaMainTeste {

	public static void main(String[] args) {
	
		Cliente Waleria = new Cliente();
		Waleria.setNome("Waleria");
		
		
		Conta cc = new ContaCorrente(Waleria);
		Conta pp = new ContaPoupanca(Waleria);

		
		cc.ImprimirExtrato();
		pp.ImprimirExtrato();
		

	}

}
