package principal;

import java.util.Scanner;

import diassemana.DiaDaSemana;
import factory.DiaSemanaFactory;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Informe numero do dia da semana: ");
		
		int numeroDiaSemana = scanner.nextInt();
	
		DiaDaSemana diaDaSemana = DiaSemanaFactory.obterDiaDaSemana(numeroDiaSemana);
		
		System.out.println(diaDaSemana.diaSemanaPorTexto());
		
		numeroDiaSemana = scanner.nextInt();
		
		diaDaSemana = DiaSemanaFactory.obterDiaDaSemana(numeroDiaSemana);
		
		System.out.println(diaDaSemana.diaSemanaPorTexto());
		
		scanner.close();

	}

}
