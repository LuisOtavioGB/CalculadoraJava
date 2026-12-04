package br.com.principal;

import java.util.Scanner;

import br.com.principal.calculadora.Calculadora;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Digite um número ");
		int n1 = sc.nextInt();
		
		System.out.println(" Digite um segundo número");
		int n2 = sc.nextInt();
		sc.nextLine();
		
		Calculadora calc = new Calculadora(n1, n2);
		
		System.out.println("Digite a operação que deseja realizar: ");
		String operador = sc.nextLine();
		
		operador.toLowerCase();
		
		if(operador.equals("soma")) {
			System.out.println(calc.soma());
		}
		if(operador.equals("subtrair")) {
			System.out.println(calc.subtrair());
		}
		if(operador.equals("multiplicar")) {
			System.out.println(calc.multiplicar());
		}
		if(operador.equals("dividir")) {
			System.out.println(calc.divide());
		}
		
		

	}

}
