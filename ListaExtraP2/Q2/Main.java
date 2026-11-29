package ListaExtraP2.Q2;

import ListaExtraP2.Q1.Horario;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Nome do filme: ");
        String filme = sc.nextLine();

        System.out.print("Horario (hora min seg): ");
        Horario h = new Horario(sc.nextInt(), sc.nextInt(), sc.nextInt());

        SessaoCinema s1 = new SessaoCinema(filme, h);

        System.out.println("Ocupar poltrona 10: " + s1.ocupa(10));
        System.out.println("Ocupar poltrona 10 novamente: " + s1.ocupa(10));
        System.out.println("Ocupar poltrona invalida 55: " + s1.ocupa(55));
        System.out.println("Vagas disponiveis em s1: " + s1.vagas());

        SessaoCinema s2 = s1.clone();
        s2.ocupa(20);
        s2.libera(10);

        System.out.println("\nPoltrona 10 em s1 (deve ser true): " + s1.verifica(10));
        System.out.println("Poltrona 10 em s2 (deve ser false): " + s2.verifica(10));
        System.out.println("Poltrona 20 em s1 (deve ser false): " + s1.verifica(20));
        System.out.println("Poltrona 20 em s2 (deve ser true): " + s2.verifica(20));

        sc.close();
    }
}
