package Fag;

import java.util.Scanner;
import Fag.metodos.Alunos;

public class Principal {
	static Scanner scan = new Scanner(System.in);
	
	public static void main(String []args) {
		for(int i=1;i<=3;i++) {
			LacosAlunos();
		}
	}

	public static void LacosAlunos() {
		System.out.println("-------------------------");
		System.out.println("Digite o nome do aluno:");
		String nome = scan.nextLine();
		System.out.println("Digite a primeira nota da prova 1");
		int notaum = scan.nextInt();
		System.out.println("Digite a segunda nota da prova 2");
		int notadois = scan.nextInt();
		System.out.println("Digite a terceira nota da prova 3");
		int notatres = scan.nextInt();
	}
}
