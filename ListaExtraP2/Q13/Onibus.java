package ListaExtraP2.Q13;

import java.util.Date;

public class Onibus {

    protected boolean[] poltronas;
    private Date data;
    private int codigoLinha;

    public Onibus(int codigoLinha, Date data) {
        this.codigoLinha = codigoLinha;
        this.data = data;
        this.poltronas = new boolean[40];
    }

    protected int getCodigoLinha() {return this.codigoLinha;}
    protected Date getData() {return this.data;}

    public int proximaLivre() {
        for(int i=0;i<poltronas.length;i++) {
            if(!poltronas[i]) return i+1;
        }
        return -1;
    }

    public boolean verifica(int poltrona) {
        if(poltrona<1||poltrona>this.poltronas.length) return false;
        return !this.poltronas[poltrona-1];
    }

    public boolean ocupa(int poltrona) {
        if(poltrona<1||poltrona>this.poltronas.length) return false;
        if(this.poltronas[poltrona-1]) return false;
        this.poltronas[poltrona-1] = true;
        return true;
    }

    public int vagas() {
        int c=0;
        for(boolean v : this.poltronas) {
            if(!v) c++;
        }
        return c;
    }

    @Override
    public Onibus clone() {
        Onibus novo = new Onibus(this.codigoLinha, this.data);
        for(int i=0;i<this.poltronas.length;i++) {
            novo.poltronas[i] = this.poltronas[i];
        }
        return novo;
    }
}
