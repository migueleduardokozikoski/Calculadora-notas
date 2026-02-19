package Fag.metodos;

public class Alunos {
	private String nome;
	private double notaum;
	private double notadois;
	private double notatres;
	
	public Alunos() {
		
	}
	
	public Alunos(String nome,double notaum , double notadois , double notatres) {
		setNome(nome);
		setNotaum(notaum);
		setNotadois(notadois);
		setNotatres(notatres);
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome != null) {
			this.nome = nome;
		}else {
			System.out.println("Está faltando o nome do aluno!");
		}
	}
	
	
	public double getNotaum() {
		return notaum;
	}
	public void setNotaum(double notaum) {
		if (notaum >=0) {
			this.notaum = notaum;
		}else {
			System.out.println("esqueceu da nota 1");
		}
	}
	
	
	public double getNotadois() {
		return notadois;
	}
	public void setNotadois(double notadois) {
		if (notadois >=0) {
			this.notadois = notadois;
		}else {
			System.out.println("esquceu da nota 2");
		}
	}
	
	
	public double getNotatres() {
		return notatres;
	}
	public void setNotatres(double notatres) {
		if (notatres >=0) {
			this.notatres = notatres;
		}else {
			System.out.println("esquceu da nota 3");
		}
	}
}
