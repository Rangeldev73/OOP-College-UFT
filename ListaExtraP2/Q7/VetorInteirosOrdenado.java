package ListaExtraP2.Q7;

public class VetorInteirosOrdenado {
    private int[] vector;
    private int size;

    public VetorInteirosOrdenado(int startCapacity) {
        if(startCapacity <= 0) this.vector = new int[1];
        else this.vector = new int[startCapacity];
        this.size = 0;
    }

    public void insert(int valor) {
        if(this.size == this.vector.length) {
            int[] novo = new int[this.size * 2];
            for(int i = 0; i < this.size; i++) novo[i] = this.vector[i];
            this.vector = novo;
        }
        int i = this.size - 1;
        while(i >= 0 && this.vector[i] > valor) {
            this.vector[i + 1] = this.vector[i];
            i--;
        }
        this.vector[i + 1] = valor;
        this.size++;
    }

    public boolean remove(int valor) {
        for(int i = 0; i < this.size; i++) {
            if(this.vector[i] == valor) {
                for (int j = i; j < this.size - 1; j++) this.vector[j] = this.vector[j + 1];
                this.size--;
                return true;
            }
        }
        return false;
    }

    public int get(int pos) {
        if(pos < 0 || pos >= this.size) return -1;
        return this.vector[pos];
    }

    public int size() { return this.size; }

    public VetorInteirosOrdenado intersecao(VetorInteirosOrdenado outro) {
        VetorInteirosOrdenado res = new VetorInteirosOrdenado(1);
        int i = 0, j = 0;
        while(i < this.size && j < outro.size) {
            if (this.vector[i] == outro.vector[j]) {
                res.insert(this.vector[i]);
                i++;
                j++;
            } else if(this.vector[i] < outro.vector[j]) {
                i++;
            } else {
                j++;
            }
        }
        return res;
    }
}
