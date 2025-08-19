package dioexercice;

import java.util.Scanner;

public class EstruturasdeControleemJava {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

		 /*
		 // 1 Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número
		 System.out.print("Digite um número para gerar a tabuada: ");
	     int numero = scanner.nextInt();

	     for (int i = 1; i <= 10; i++) {
	    	 int resultado = numero * i;

	         System.out.println(numero + " x " + i + " = " + resultado);
	        }
		 
		 // 2 Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC(IMC = peso/(altura * altura)) e seja exibida a mensagem de acordo com o resultado
		 Locale.setDefault(Locale.US);
		 
		 System.out.print("Digite seu peso em kg: ");
	     double peso = scanner.nextDouble();

	     System.out.print("Digite sua altura em metros: ");
	     double altura = scanner.nextDouble();

	     double imc = peso / (altura * altura);

	     System.out.printf("\nSeu IMC é: %.2f\n", imc);
	        
	     String classificacao;

	     if (imc <= 18.5) {
	     	classificacao = "Abaixo do peso";
	        } 
	     else if (imc >= 18.6 && imc <= 24.9) {
	     	classificacao = "Peso ideal";
	        } 
	     else if (imc >= 25.0 && imc <= 29.9) {
	     	classificacao = "Levemente acima do peso";
	        } 
	     else if (imc >= 30.0 && imc <= 34.9) {
	     	classificacao = "Obesidade Grau I";
	        } 
	     else if (imc >= 35.0 && imc <= 39.9) {
	     	classificacao = "Obesidade Grau II (Severa)";
	        } 
	     else { 
	     	classificacao = "Obesidade Grau III (Mórbida)";
	        }

	     System.out.println("Classificação: " + classificacao);
	     
	     // 3 Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente;
	     System.out.print("Digite o primeiro número: ");
	     int primeiroNumero = scanner.nextInt();

	     System.out.print("Digite o segundo número (maior que o primeiro): ");
	     int segundoNumero = scanner.nextInt();
	     scanner.nextLine();

	     System.out.print("Escolha 'par' ou 'impar': ");
	     String escolha = scanner.nextLine();

	     System.out.println("Resultado: %n");

	     for (int i = segundoNumero; i >= primeiroNumero; i--) {

	     	if ((escolha.equals("par") && i % 2 == 0) || (escolha.equals("impar") && i % 2 != 0)) {
	        	System.out.println(i);
	            }
	        }

		 // 4 Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados
		 System.out.println("Informe um número: ");
		 int numero = scanner.nextInt();
		 
		 boolean verificacao = true;
		 
		 while (verificacao) {
			 System.out.println("Informe o número para verificação: ");
			 int paraVerificar = scanner.nextInt();
			 
			 if(paraVerificar < numero) {
				 System.out.printf("Informe um número maior que %d%n", numero);
				 continue;
			 }
			 
			 var resultado = paraVerificar % numero;
			 verificacao = resultado == 0;
			 System.out.printf("%s %% %s = %s%n", paraVerificar, numero, resultado);
		 }
		 */
	}
}