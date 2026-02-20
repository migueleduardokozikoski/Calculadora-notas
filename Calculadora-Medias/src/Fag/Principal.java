package Fag;

import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CALCULADORA DE NOTAS ===\n");
        
        // Laço FOR para processar 3 alunos
        for (int i = 1; i <= 3; i++) {
            System.out.println("--- ALUNO " + i + " ---");
            
            // Pedir nome do aluno
            System.out.print("Nome do aluno: ");
            String nome = scanner.nextLine();
            
            // Pedir as 3 notas
            System.out.print("Nota 1: ");
            double nota1 = scanner.nextDouble();
            
            System.out.print("Nota 2: ");
            double nota2 = scanner.nextDouble();
            
            System.out.print("Nota 3: ");
            double nota3 = scanner.nextDouble();
            
            // Consumir a quebra de linha
            scanner.nextLine();
            
            // Calcular média
            double media = calcularMedia(nota1, nota2, nota3);
            
            // Verificar aprovação
            String status = verificarAprovacao(media);
            
            // Exibir resultado
            exibirResultado(nome, media, status);
            
            System.out.println(); // Linha em branco
        }
        
        System.out.println("=== FIM DO PROGRAMA ===");
        scanner.close();
    }
    
    // Método 1: Calcular média de 3 notas
    public static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }
    
    // Método 2: Verificar aprovação baseada na média
    public static String verificarAprovacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
    
    // Método 3: Exibir resultado formatado
    public static void exibirResultado(String nome, double media, String status) {
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.2f%n", media);
        System.out.println("Status: " + status);
        
        // Mensagem adicional baseada no status
        if (status.equals("Aprovado")) {
            System.out.println("🎉 Parabéns! Você foi aprovado!");
        } else {
            System.out.println("📚 Estude mais para a próxima vez!");
        }
    }
}
