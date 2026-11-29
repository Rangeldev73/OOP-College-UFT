package ListaExtraP2.Q2;

import ListaExtraP2.Q1.Horario;

public class SessaoCinema {

    private String nomeFilme;
    private Horario horario;
    private boolean[] ocupadas = new boolean[50];

    public SessaoCinema(String nomeFilme, Horario horario) {
        this.nomeFilme = nomeFilme;
        this.horario = horario;
    }

    public boolean ocupa(int nPoltrona) {
        if(nPoltrona<1||nPoltrona>50) return false;
        if(ocupadas[nPoltrona-1]) return false;
        ocupadas[nPoltrona-1] = true;
        return true;
    }

    public boolean libera(int nPoltrona) {
        if(nPoltrona<1||nPoltrona>50) return false;
        if(!ocupadas[nPoltrona-1]) return false;
        ocupadas[nPoltrona-1] = false;
        return true;
    }

    public boolean verifica(int nPoltrona) {
        if(nPoltrona<1||nPoltrona>50) return false;
        return ocupadas[nPoltrona-1];
    }

    public int vagas() {
        int c=0;
        for(int i=0;i<ocupadas.length;i++) {
            if(!ocupadas[i]) c++;
        }
        return c;
    }

    @Override
    public SessaoCinema clone() {
        SessaoCinema nova = new SessaoCinema(this.nomeFilme, this.horario.clone());
        nova.ocupadas = this.ocupadas.clone();
        return nova;
    }
}
