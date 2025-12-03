package Fag;

import java.util.Scanner;

public class Principal {
	static Scanner scan = new Scanner(System.in);
	
	public static void main(String []args) {
		LacosAlunos();
	}
	
	public static void LacosAlunos() {
		for(int i=1;i<=3;i++) {
			PerguntasAlunos();
		}
	}
	
	public static void PerguntasAlunos() {
		System.out.println("-------------------------");
		System.out.println("Digite o nome do aluno:");
		System.out.println("Dgite a primeira nota:");
		System.out.println("Digite a segunda nota:");
		System.out.println("Digite a terceira nota:");
		System.out.println("-------------------------");
	}
}
