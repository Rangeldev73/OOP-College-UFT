import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int cap = sc.nextInt();
        int andares = sc.nextInt();
        Elevador e1 = new Elevador(cap, andares);

        int qtdEntra = sc.nextInt();
        for(int i=0;i<qtdEntra;i++) System.out.println("Entrou? " + e1.entra());

        int qtdSobe = sc.nextInt();
        for(int i=0;i<qtdSobe;i++) System.out.println("Subiu? " + e1.sobe());

        System.out.println("Andar: " + e1.getAndarAtual() + " | Pessoas: " + e1.getPessoasPresentes());

        Elevador e2 = e1.clone();
        e1.desce();
        e1.sai();

        System.out.println("e1 -> Andar: " + e1.getAndarAtual() + " | Pessoas: " + e1.getPessoasPresentes());
        System.out.println("e2 (clone) -> Andar: " + e2.getAndarAtual() + " | Pessoas: " + e2.getPessoasPresentes());

        sc.close();
    }
}
