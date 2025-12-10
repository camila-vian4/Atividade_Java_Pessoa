package Atividade_POO;

public class Principal {
	
	public static void main(String[] args) {

	Pessoa pessoa1 = new Pessoa();
	pessoa1.nome = "Guilherme";
	pessoa1.idade = 20;
	pessoa1.sexo = "Masculino";
	pessoa1.velocidade = "60m por minuto\n";
	pessoa1.movimentar();
	
	pessoa1.status();
	pessoa1.parada();
	
	System.out.println(" ");
	
	System.out.println("\n- - - - - - - - - - - - - - - - - \n\n");
	
	Pessoa pessoa2 = new Pessoa();
	pessoa2.nome = "Álvaro";
	pessoa2.idade = 24;
	pessoa2.sexo = "Masculino";
	pessoa2.velocidade = "0m por minuto\n";
	pessoa2.parar();
	
	pessoa2.status();
	pessoa2.parada();
	
	System.out.println(" ");
	System.out.println(" ");
	
	}
}
