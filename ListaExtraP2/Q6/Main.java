package ListaExtraP2.Q6;

public class Main {
    public static void main(String[] args) {
        int[] resultado = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};
        Sorteio s = new Sorteio(resultado);

        Aposta a1 = new Aposta(s);
        int[] nums1 = {5, 10, 99, 99, 99, 99, 99, 99, 99, 99};
        for(int n : nums1) a1.adicionarNumero(n);
        a1.adicionarNumero(60);

        Aposta a2 = new Aposta(s);
        int[] nums2 = {99, 99, 99, 99, 99, 99, 99, 99, 45, 50};
        for(int n : nums2) a2.adicionarNumero(n);

        Aposta a3 = new Aposta(s);
        int[] nums3 = {5, 10, 15, 99, 99, 99, 99, 99, 99, 99};
        for(int n : nums3) a3.adicionarNumero(n);

        System.out.println("A1 -> Acertos: " + a1.acertos() + " | Pontos: " + a1.pontos());
        System.out.println("A2 -> Acertos: " + a2.acertos() + " | Pontos: " + a2.pontos());
        System.out.println("A3 -> Acertos: " + a3.acertos() + " | Pontos: " + a3.pontos());

        System.out.println("\nmelhor(a1, a2) [esperado 5.0]: " + a1.melhor(a2));

        System.out.println("melhor(a2, a3) [esperado 4.5]: " + a2.melhor(a3));

        System.out.println("melhor(a1, a1) [esperado 3.0]: " + a1.melhor(a1));
    }
}
