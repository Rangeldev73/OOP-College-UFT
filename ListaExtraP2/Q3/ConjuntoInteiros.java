package ListaExtraP2.Q3;

public class ConjuntoInteiros {

    private int[] conjunto;
    private int size;

    public ConjuntoInteiros(int capacidadeInicial) {
        if(capacidadeInicial <= 0) this.conjunto = new int[1];
        else this.conjunto = new int[capacidadeInicial];
        this.size = 0;
    }

    public boolean contem(int valor) {
        for(int i=0;i<this.size;i++) {
            if(valor==this.conjunto[i]) return true;
        }
        return false;
    }

    public void inserir(int valor) {
        if(contem(valor)) return;
        if(this.size == this.conjunto.length) {
            int[] newVector = new int[this.conjunto.length*2];
            for(int i=0;i<this.conjunto.length;i++) newVector[i] = this.conjunto[i];
            this.conjunto = newVector;
        }
        this.conjunto[size] = valor;
        this.size++;
    }

    public int tamanho() {return this.size;}

    public ConjuntoInteiros uniao(ConjuntoInteiros outro) {
        ConjuntoInteiros novo = new ConjuntoInteiros(this.size + outro.size);
        for(int i=0;i<this.size;i++) {
            novo.inserir(this.conjunto[i]);
        }
        for(int j=0;j<outro.size;j++) {
            novo.inserir(outro.conjunto[j]);
        }
        return novo;
    }
}
