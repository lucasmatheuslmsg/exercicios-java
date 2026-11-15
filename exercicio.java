import java.util.Scanner;
// Sistema para calcular 3 notas de um aluno
public class exercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a nota do aluno 1:");
        Double aluno1 = scanner.nextDouble();
        System.out.println("Digite a nota do aluno 2:");
        Double aluno2 = scanner.nextDouble();
        System.out.println("Digite a nota do aluno 3:");
        Double aluno3 = scanner.nextDouble();
        System.out.print("Notas dos alunos: " + aluno1 + ", " + aluno2 + ", " + aluno3);
        double media = (aluno1 + aluno2 + aluno3) / 3;
        System.out.println("A média das notas é: " + media);
        if (media >= 7) {
            System.out.print("Aprovado");
        }
        else {
            System.out.print("Reprovado");
        }
        scanner.close();
    }
}