package ListaExtraP2.Q16;

public class Main {
    public static void main(String[] args) {
        int[] maximas = {200, 200, 200, 200, 200};
        GabaritoRedacao gab = new GabaritoRedacao(maximas);

        AvaliacaoRedacao r1 = new AvaliacaoRedacao(gab);
        r1.registrarNota(120);
        r1.registrarNota(140);
        r1.registrarNota(100);
        r1.registrarNota(160);
        r1.registrarNota(180);
        r1.registrarNota(200);

        AvaliacaoRedacao r2 = new AvaliacaoRedacao(gab);
        r2.registrarNota(200);
        r2.registrarNota(200);
        r2.registrarNota(100);
        r2.registrarNota(100);
        r2.registrarNota(200);

        System.out.println("R1 -> Comp: "+r1.competenciasAtingidas()+" | Final: "+r1.notaFinal());
        System.out.println("R2 -> Comp: "+r2.competenciasAtingidas()+" | Final: "+r2.notaFinal());
        System.out.println("Melhor (4 comp vs 3 comp): "+r1.melhor(r2));
    }
}
