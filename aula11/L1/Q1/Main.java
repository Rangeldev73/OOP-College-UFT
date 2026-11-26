package aula11.L1.Q1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Matrícula do aluno 1: ");
        String mat1 = sc.nextLine();
        System.out.print("Nome do aluno 1: ");
        String nome1 = sc.nextLine();
        System.out.print("Nota 1: ");
        double n1_a1 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        System.out.print("Nota 2: ");
        double n2_a1 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        System.out.print("Nota do trabalho: ");
        double nt_a1 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

        Aluno aluno1 = new Aluno(mat1, nome1, n1_a1, n2_a1, nt_a1);
        System.out.printf("Aluno: %s (Matrícula: %s)\n", aluno1.getNome(), aluno1.getMatricula());
        System.out.printf("Média do aluno: %.2f\n", aluno1.media());
        double notaF1 = aluno1.precisaFinal();
        if(notaF1==0) System.out.println("Situação: Aprovado direto!");
        else System.out.printf("Situação: Precisa tirar %.2f na prova final.\n", notaF1);

        System.out.println("-----------------------------------");

        System.out.print("Matrícula do aluno 2: ");
        String mat2 = sc.nextLine();
        System.out.print("Nome do aluno 2: ");
        String nome2 = sc.nextLine();
        System.out.print("Nota 1: ");
        double n1_a2 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        System.out.print("Nota 2: ");
        double n2_a2 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        System.out.print("Nota do trabalho: ");
        double nt_a2 = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

        Aluno aluno2 = new Aluno(mat2, nome2, n1_a2, n2_a2, nt_a2);
        System.out.printf("Aluna: %s (Matrícula: %s)\n", aluno2.getNome(), aluno2.getMatricula());
        System.out.printf("Média da aluna: %.2f\n", aluno2.media());
        double notaF2 = aluno2.precisaFinal();
        if(notaF2==0) System.out.println("Situação: Aprovada direto!");
        else System.out.printf("Situação: Precisa tirar %.2f na prova final.\n", notaF2);

        sc.close();
    }
}
