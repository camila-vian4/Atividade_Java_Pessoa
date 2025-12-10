package Atividade_POO;

public class Pessoa {

	String nome;
	int idade;
	String sexo;
	String velocidade;
	boolean movimento;
	
	void status() {
		
		System.out.println("- Nome: " + this.nome);
		System.out.println("- Idade: " + this.idade);
		System.out.println("- Sexo: " + this.sexo);
		System.out.println("- Velocidade: " + this.velocidade);
		System.out.println("A pessoa está em movimento? " + this.movimento);
		
	}
	
	void parada() {
		if (this.movimento == false) {
			System.out.println("A pessoa está parada!");
			
		}
		
		else {
			
			System.out.println("A pessoa está em movimento!");
		}
		
	}
	
	void parar() {
		this.movimento = false;
		
	}
	
	void movimentar() {
		this.movimento = true;
	}
	
}
