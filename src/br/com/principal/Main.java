package br.com.principal;

import java.util.Scanner;

import br.com.principal.calculadora.Calculadora;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Primeiro número: ");
		double a = sc.nextDouble();
		
		System.out.println("Operação (+, -, *, / ):");
		char op = sc.next().charAt(0);
		
		System.out.println("Segundo número: ");
		double b = sc.nextDouble();
		
		double resultado;
			switch (op) {
				case '+': resultado = a + b; break; 
				case '-': resultado = a - b; break;
				case '*': resultado = a * b; break;
				case '/':
					if(b == 0) {
						System.out.println("Erro: divisão por zero");
						return;
					}
					resultado = a / b;
					break;
				default:
					System.out.println("Operação inválida ");
					return;
			}
		
		System.out.println("Resultado: " + resultado);
		sc.close();

	}

}
