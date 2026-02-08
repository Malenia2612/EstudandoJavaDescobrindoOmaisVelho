package entities;

import java.util.Locale;
import java.util.Scanner;

public class Nomes {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		String[] nome = new String[5];
		int[] idades = new int[5];
		
		for (int i = 0; i < 5; i++) {
			System.out.print("Digite o Nome da Pessoa " + (i + 1) + ":");
			nome[i] = sc.next();
			
			System.out.print("Digite a Idade da Pessoa: ");
			idades[i] = sc.nextInt();
		}
		
		int maisVelha = 0;
		
		for (int i = 1; i < 5; i++) {
			
			if (idades[i] > idades[maisVelha]) {
				maisVelha = i;
			}
			
		}
		
		System.out.printf("A pessoa mais velha é %s e tem %d anos: ",
				nome[maisVelha], 
				idades[maisVelha]);
		
		sc.close();

	}

}
