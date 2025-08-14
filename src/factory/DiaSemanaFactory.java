package factory;

import java.util.HashMap;
import java.util.Map;

import diassemana.DiaDaSemana;
import diassemana.Domingo;
import diassemana.Segunda;
import diassemana.Terca;

public class DiaSemanaFactory {
	
	private static Map<Integer, DiaDaSemana> diaDaSemanaMap = new HashMap<>();
	
	public static DiaDaSemana obterDiaDaSemana(int numeroDiaSemana) {
			diaDaSemanaMap.put(1, new Domingo());
			diaDaSemanaMap.put(2, new Segunda());
			diaDaSemanaMap.put(3, new Terca());
			return diaDaSemanaMap.get(numeroDiaSemana);
		}
		

	

}
