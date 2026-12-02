package ListaExtraP2.Q15;

import aula11.L1.Q2.Data;

public class Main {
    public static void main(String[] args) {
        MedicaoClimatica[] medicoes = {
            new MedicaoClimatica("EST01", new Data(2, 12, 2026), 30.0, 38.0, 36.0),
            new MedicaoClimatica("EST02", new Data(2, 12, 2026), 25.0, 32.0, 28.0)
        };

        for(int i=0; i<medicoes.length; i++) {
            System.out.println("Media "+(i+1)+": "+medicoes[i].mediaPonderada());
            System.out.println("Excesso "+(i+1)+": "+medicoes[i].excessoCalor());
        }

        System.out.println("Compara (1 vs 2): "+medicoes[0].compara(medicoes[1]));
        System.out.println("Compara (2 vs 1): "+medicoes[1].compara(medicoes[0]));

        MedicaoClimatica copia = medicoes[0].clone();
        if(copia!=medicoes[0] && copia.compara(medicoes[0])==0) {
            System.out.println("Clone OK (instancias diferentes, mesma media)");
        }
    }
}
