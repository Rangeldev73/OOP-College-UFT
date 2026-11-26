package aula11.L2.Q1;

import aula11.L1.Q2.Data;

public class Main {

    public static void main(String[] args) {
        Data dataVoo = new Data(20, 11, 2026);
        VooFumantes vf = new VooFumantes(2050, dataVoo, 10, 3);

        System.out.printf("Voo: %d | Total de vagas: %d | Fumantes: %d\n", vf.getVoo(), vf.maxVagas(), vf.cadeirasFumantes());
        System.out.println("-----------------------------------");
        System.out.println("Cadeira 1: " + vf.tipo(1));
        System.out.println("Cadeira 7: " + vf.tipo(7));
        System.out.println("Cadeira 8: " + vf.tipo(8));
        System.out.println("Cadeira 10: " + vf.tipo(10));
        System.out.println("-----------------------------------");
        System.out.println("Ocupou cadeira 10: " + vf.ocupa(10));
        System.out.println("Ocupou cadeira 15: " + vf.ocupa(15));
        System.out.println("Vagas livres: " + vf.vagas());
    }
}
