package dioexercice;

import java.util.Scanner;

public class FundamentosdaLinguagemdeProgramaçãoJava {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// 1 Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"
		
		System.out.print("Olá! Digite o seu nome: ");
		String name = sc.nextLine();
		
		System.out.print("Olá! Digite a sua idade: ");
		int age = sc.nextInt();
		
		System.out.printf("Olá %s você tem %d anos", name, age);
	}
}