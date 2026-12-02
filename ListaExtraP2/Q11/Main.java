package ListaExtraP2.Q11;

public class Main {
    public static void main(String[] args) {
        int[] segredo = {1, 2, 3, 4, 5, 6};
        SenhaCofre cofre = new SenhaCofre(segredo);

        TentativaCofre t1 = new TentativaCofre(cofre);
        for(int d : segredo) t1.digitar(d);
        t1.digitar(9);

        TentativaCofre t2 = new TentativaCofre(cofre);
        int[] erroInicio = {1, 2, 9, 9, 9, 9};
        for(int d : erroInicio) t2.digitar(d);

        TentativaCofre t3 = new TentativaCofre(cofre);
        int[] erroFim = {9, 9, 9, 9, 5, 6};
        for(int d : erroFim) t3.digitar(d);

        System.out.println("t1 abriu? (esperado true): " + t1.abriu() + " | pts: " + t1.pontuacao());
        System.out.println("t2 abriu? (esperado false): " + t2.abriu() + " | pts: " + t2.pontuacao());
        System.out.println("t3 abriu? (esperado false): " + t3.abriu() + " | pts: " + t3.pontuacao());
        System.out.println("melhor(t2, t3) [empate acertos -> vence t3 com 4.0]: " + t2.melhor(t3));
    }
}
