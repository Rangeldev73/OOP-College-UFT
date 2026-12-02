package ListaExtraP2.Q18;

import aula11.L1.Q2.Data;

public class Hotel {

    protected boolean[] quartos;
    protected Data data;
    protected String nomeHotel;

    public Hotel(String nomeHotel, Data data) {
        this.nomeHotel = nomeHotel;
        this.data = data;
        this.quartos = new boolean[80];
    }

    public int vagas() {
        int livres = 0;
        for(int i=0;i<this.quartos.length;i++) {
            if(!this.quartos[i]) livres++;
        }
        return livres;
    }

    public int proximoLivre() {
        for(int i=0;i<this.quartos.length;i++) {
            if(!this.quartos[i]) return i+1;
        }
        return -1;
    }

    public boolean verifica(int quarto) {
        if(quarto<1||quarto>this.quartos.length) return false;
        return this.quartos[quarto-1];
    }

    public boolean reservar(int quarto) {
        if(quarto<1||quarto>this.quartos.length||this.quartos[quarto-1]) return false;
        this.quartos[quarto-1] = true;
        return true;
    }

    @Override
    public Hotel clone() {
        Hotel novo = new Hotel(this.nomeHotel, this.data.clone());
        for(int i=0;i<this.quartos.length;i++) novo.quartos[i] = this.quartos[i];
        return novo;
    }
}
