package ListaExtraP2.Q1;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Horario 1 (hora min seg): ");
        Horario h1 = new Horario(sc.nextInt(), sc.nextInt(), sc.nextInt());

        System.out.print("Horario 2 (hora min seg): ");
        Horario h2 = new Horario(sc.nextInt(), sc.nextInt(), sc.nextInt());

        System.out.println("\nh1: " + h1.toString());
        System.out.println("h2: " + h2.toString());
        System.out.println("compara(h1, h2): " + h1.compara(h2));

        Horario h3 = h1.clone();
        System.out.println("Clone de h1 (h3): " + h3);
        System.out.println("compara(h1, h3): " + h1.compara(h3));

        sc.close();
    }
}
