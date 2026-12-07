public class Elevador {

    private int andarAtual;
    private int totalAndares;
    private int capacidade;
    private int pessoasPresentes;

    public Elevador(int capacidade,int totalAndares) {
        this.capacidade = capacidade>0 ? capacidade : 1;
        this.totalAndares = totalAndares>0 ? totalAndares : 1;
        andarAtual = 0;
        pessoasPresentes = 0;
    }

    public boolean entra() {
        if(pessoasPresentes<capacidade) {
            pessoasPresentes++;
            return true;
        }
        return false;
    }

    public boolean sai() {
        if(pessoasPresentes>0) {
            pessoasPresentes--;
            return true;
        }
        return false;
    }

    public boolean sobe() {
        if(andarAtual<totalAndares) {
            andarAtual++;
            return true;
        }
        return false;
    }

    public boolean desce() {
        if(andarAtual>0) {
            andarAtual--;
            return true;
        }
        return false;
    }

    public int getAndarAtual() {return andarAtual;}
    public int getPessoasPresentes() {return pessoasPresentes;}
    public int getCapacidade() {return capacidade;}
    public int getTotalAndares() {return totalAndares;}

    @Override
    public Elevador clone() {
        Elevador novo = new Elevador(capacidade, totalAndares);
        novo.andarAtual = this.andarAtual;
        novo.pessoasPresentes = this.pessoasPresentes;
        return novo;
    }
}
