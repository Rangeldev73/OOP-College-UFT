package aula11.L2.Q1;

import aula11.L1.Q2.Data;

public class Main {
    public static void main(String[] args) {
        Data dataVoo = new Data(20, 11, 2026);
        VooFumantes vf = new VooFumantes(2050, dataVoo, 10, 3);

        System.out.println("=== VOO FUMANTES ===");
        System.out.println("Voo nº: " + vf.getVoo());
        System.out.println("Máximo de vagas: " + vf.maxVagas());
        System.out.println("Vagas para fumantes: " + vf.cadeirasFumantes());

        System.out.println("\nTipo da cadeira 1 (esperado N): " + vf.tipo(1));
        System.out.println("Tipo da cadeira 7 (esperado N): " + vf.tipo(7));
        System.out.println("Tipo da cadeira 8 (esperado F): " + vf.tipo(8));
        System.out.println("Tipo da cadeira 10 (esperado F): " + vf.tipo(10));

        System.out.println("\nOcupando cadeira 10: " + vf.ocupa(10)); 
        System.out.println("Tentando ocupar cadeira 15 (não existe nesse voo): " + vf.ocupa(15));
        System.out.println("Vagas livres restantes (esperado 9): " + vf.vagas());
    }
}
