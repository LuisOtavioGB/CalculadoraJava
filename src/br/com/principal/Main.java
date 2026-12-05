package br.com.principal;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double resultado = 0;
		boolean valido = true;
		
		System.out.println("Digite um número: ");
		double n1 = sc.nextDouble();				
		
		System.out.println("Digite um segundo número: ");
		double n2 = sc.nextDouble();
		
		System.out.printf("Você digitou: %.2f e %.2f \n", n1, n2);
		
		System.out.println("Digite uma operação: + , - , * , /, %");
		char operacao = sc.next().charAt(0);
		
		System.out.println("Operação desejada foi: " + operacao);
		
		switch(operacao) {
			case '+':
				resultado = n1 + n2;
				break;
			case '-':
				resultado = n1 - n2;
				break;
			case '*':
				resultado = n1 * n2;
				break;
			case '/':
				if(n2 != 0) {
					resultado = n1 / n2;					
				}else {
					System.out.println("Valor é igual a 0");
					valido = false;
				}				
				break;
			case '%':
				if(n2 != 0) {
					resultado = n1 % n2;
				}else {
					System.out.println("Valor é igual a 0");
					valido = false;
				}
				break;
			default:
				System.out.println("Operação inválida");
				valido = false;
		}
		
		if(valido) {
			System.out.println("Resultado: " + resultado);
		}
		
		
		sc.close();
	}

}
