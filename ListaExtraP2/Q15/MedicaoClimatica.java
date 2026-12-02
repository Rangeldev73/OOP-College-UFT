package ListaExtraP2.Q15;

import aula11.L1.Q2.Data;

public class MedicaoClimatica {

    private static final double PESO_MANHA = 2;
    private static final double PESO_TN = 4;
    private static final double TEMP_TETO = 35;

    private String codigo;
    private Data data;
    private double tManha;
    private double tTarde;
    private double tNoite;

    public MedicaoClimatica(String codigo, Data data, double tManha, double tTarde, double tNoite) {
        this.codigo = codigo;
        this.data = data;
        this.tManha = tManha;
        this.tTarde = tTarde;
        this.tNoite = tNoite;
    }

    public double mediaPonderada() {
        double somaPesos = PESO_MANHA+(2*PESO_TN);
        return ((tManha*PESO_MANHA)+(tTarde*PESO_TN)+(tNoite*PESO_TN))/somaPesos;
    }

    public double excessoCalor() {
        if(this.mediaPonderada()<=TEMP_TETO) return 0.0;
        return this.mediaPonderada() - TEMP_TETO;
    }

    public int compara(MedicaoClimatica outra) {
        if(this.mediaPonderada()!=outra.mediaPonderada()) return this.mediaPonderada()>outra.mediaPonderada() ? 1 : -1;
        return 0;
    }

    @Override
    public MedicaoClimatica clone() {
        return new MedicaoClimatica(codigo, this.data.clone(), tManha, tTarde, tNoite);
    }
}
