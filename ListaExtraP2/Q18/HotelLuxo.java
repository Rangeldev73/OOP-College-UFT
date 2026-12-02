package ListaExtraP2.Q18;

import aula11.L1.Q2.Data;

public class HotelLuxo extends Hotel {

    private int nCoberturas;

    public HotelLuxo(String nomeHotel, Data data, int totalQuartos, int nCoberturas) {
        super(nomeHotel, data);
        if(totalQuartos>=1) this.quartos = new boolean[totalQuartos];
        else this.quartos = new boolean[1];

        if(nCoberturas<0) this.nCoberturas = 0;
        else if(nCoberturas>this.quartos.length) this.nCoberturas = this.quartos.length;
        else this.nCoberturas = nCoberturas;
    }

    public int maxQuartos() {return this.quartos.length;}
    public int qtdCobertura() {return this.nCoberturas;}

    public char categoria(int quarto) {
        if(quarto<1||quarto>this.maxQuartos()) return 'I';
        if(quarto>this.maxQuartos()-this.nCoberturas) return 'C';
        return 'P';
    }

    @Override
    public HotelLuxo clone() {
        HotelLuxo novo = new HotelLuxo(this.nomeHotel, this.data.clone(), this.maxQuartos(), this.nCoberturas);
        for(int i=0;i<this.maxQuartos();i++) novo.quartos[i] = this.quartos[i];
        return novo;
    }
}
