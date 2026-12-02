package ListaExtraP2.Q13;

import java.util.Date;

public class OnibusLeito extends Onibus {

    private int qtdLeito;

    public OnibusLeito(int codigoLinha, Date data, int totalPoltronas, int qtdLeito) {
        super(codigoLinha, data);
        this.poltronas = new boolean[totalPoltronas];
        this.qtdLeito = qtdLeito;
    }

    public int maxPoltronas() {return this.poltronas.length;}
    public int qtdPoltronasLeito() {return this.qtdLeito;}

    public char tipo(int poltrona) {
        if(poltrona<1||poltrona>this.poltronas.length) return 'I';
        if(poltrona>this.poltronas.length-this.qtdLeito) return 'L';
        return 'C';
    }

    @Override
    public OnibusLeito clone() {
        OnibusLeito novo = new OnibusLeito(this.getCodigoLinha(), this.getData(), this.poltronas.length, this.qtdLeito);
        for(int i=0;i<this.poltronas.length;i++) {
            novo.poltronas[i] = this.poltronas[i];
        }
        return novo;
    }
}
