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
		String Nome = scan.nextLine();
		System.out.println("Digite a primeira nota da prova 1");
		int Nota1 = scan.nextInt();
		System.out.println("Digite a segunda nota da prova 2");
		int Nota2 = scan.nextInt();
		System.out.println("Digite a terceira nota da prova 3");
		int nota3 = scan.nextInt();
	}
}
