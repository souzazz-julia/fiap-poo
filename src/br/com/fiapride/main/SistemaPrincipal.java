package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Fogao;

public class SistemaPrincipal {

	public static void main(String[] args) {
		
		// primeiro passageiro
		Passageiro passageiro1 = new Passageiro();
		passageiro1.nome = "Ana Silva";
		passageiro1.saldo = 50.0;
		
		// segundo passageiro
		Passageiro passageiro2 = new Passageiro();
		passageiro2.nome = "Carlos Souza";
		passageiro2.saldo = 12.50;
		
		// visualização no console
		System.out.println("--- Sistema FiapRide + A Cozinha ---");
		System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$" + passageiro1.saldo);
		System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$" + passageiro2.saldo);
		
		Fogao meuFogao = new Fogao();
		meuFogao.tamanho = 120.0;
		meuFogao.ligado = false;
		meuFogao.cor = "Rosa";
		
		Fogao fogaoAlheio = new Fogao();
		fogaoAlheio.tamanho = 90.0;
		fogaoAlheio.ligado = true;
		fogaoAlheio.cor = "Verde";
		
		System.out.println("Meu fogão tem " + meuFogao.tamanho + "cm de altura");
		System.out.println("O fogão alheio tem " + fogaoAlheio.tamanho + "cm de altura");

	}

}