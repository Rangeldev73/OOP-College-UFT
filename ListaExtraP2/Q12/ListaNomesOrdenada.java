package ListaExtraP2.Q12;

public class ListaNomesOrdenada {

    private String[] vetor;
    private int size;

    public ListaNomesOrdenada(int ci) {
        if(ci<=0) this.vetor = new String[1];
        else this.vetor = new String[ci];
        this.size = 0;
    }

    private boolean contem(String nome) {
        for(int i=0;i<this.size;i++) {
            if(this.vetor[i].equalsIgnoreCase(nome)) return true;
        }
        return false;
    }

    public void insert(String nome) {
        if(nome==null||contem(nome)) return;
        if(this.size==this.vetor.length) {
            String[] novo = new String[this.vetor.length*2];
            for(int i=0;i<this.size;i++) novo[i] = this.vetor[i];
            this.vetor = novo;
        }
        int i = this.size-1;
        while(i>=0&&this.vetor[i].compareToIgnoreCase(nome)>0) {
            this.vetor[i+1] = this.vetor[i];
            i--;
        }
        this.vetor[i+1] = nome;
        this.size++;
    }

    public boolean remove(String nome) {
        if(nome==null) return false;
        for(int i=0;i<this.size;i++) {
            if(this.vetor[i].equalsIgnoreCase(nome)) {
                for(int j=i;j<this.size-1;j++) this.vetor[j] = this.vetor[j+1];
                this.vetor[this.size-1] = null;
                this.size--;
                return true;
            }
        }
        return false;
    }

    public String get(int pos) {
        if(pos<0||pos>=this.size) return null;
        return this.vetor[pos];
    }

    public int size() {return this.size;}

    public ListaNomesOrdenada diferenca(ListaNomesOrdenada outra) {
        ListaNomesOrdenada res = new ListaNomesOrdenada(1);
        int i=0,j=0;
        while(i<this.size&&j<outra.size) {
            int compara = this.vetor[i].compareToIgnoreCase(outra.vetor[j]);
            if(compara<0) {
                res.insert(this.vetor[i]);
                i++;
            } else if(compara==0) {
                i++;
                j++;
            } else {
                j++;
            }
        }
        while(i<this.size) {
            res.insert(this.vetor[i]);
            i++;
        }
        return res;
    }
}
