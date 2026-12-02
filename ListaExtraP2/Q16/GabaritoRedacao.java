package ListaExtraP2.Q16;

public class GabaritoRedacao {

    private int[] notasCompetencias;

    public GabaritoRedacao(int[] notas) {
        this.notasCompetencias = notas.clone();
    }

    public int notaMaxima(int competencia) {
        if(competencia<1||competencia>this.notasCompetencias.length) return -1;
        return notasCompetencias[competencia-1];
    }
}
