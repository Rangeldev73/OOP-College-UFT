package ListaExtraP2.Q17;

public class FilaTamanhoOrdenado {

    private String[] vetor;
    private int size;

    public FilaTamanhoOrdenado(int cI) {
        if(cI<1) this.vetor = new String[1];
        else this.vetor = new String[cI];
        this.size = 0;
    }

    public void insert(String texto) {
        if(this.size>=this.vetor.length) {
            String[] novo = new String[this.vetor.length*2];
            for(int i=0;i<this.size;i++) novo[i] = this.vetor[i];
            this.vetor = novo;
        }
        int i = this.size - 1;
        while(i>=0 && (this.vetor[i].length()>texto.length() ||
            (this.vetor[i].length()==texto.length() && this.vetor[i].compareTo(texto)>0))) {
            this.vetor[i+1] = this.vetor[i];
            i--;
        }
        this.vetor[i+1] = texto;
        this.size++;
    }

    public String removerPrimeiro() {
        if(this.size==0) return null;
        String primeira = vetor[0];
        for(int i=0;i<this.size-1;i++) vetor[i] = vetor[i+1];
        vetor[this.size-1] = null;
        this.size--;
        return primeira;
    }

    public String get(int pos) {
        if(pos<0||pos>=this.size) return null;
        return vetor[pos];
    }

    public int size() {return size;}

    public FilaTamanhoOrdenado merge(FilaTamanhoOrdenado outra) {
        FilaTamanhoOrdenado nova = new FilaTamanhoOrdenado(this.size+outra.size);
        for(int i=0;i<this.size;i++) nova.insert(this.vetor[i]);
        for(int i=0;i<outra.size;i++) nova.insert(outra.vetor[i]);
        return nova;
    }
}
