package ListaExtraP2.Q8;

import java.util.Date;

public class EstacionamentoVip extends Estacionamento {

    private int vagasVip;

    public EstacionamentoVip(String nome, Date data, int totalVagas, int vagasVip) {
        super(nome, data);
        this.vagas = new boolean[totalVagas];
        this.vagasVip = vagasVip;
    }

    public int maxVagas() {return this.vagas.length;}
    public int qtdVagasVip() {return this.vagasVip;}

    public char tipo(int vaga) {
        if(vaga>=1&&vaga<=this.vagasVip) return 'V';
        return 'C';
    }
}
