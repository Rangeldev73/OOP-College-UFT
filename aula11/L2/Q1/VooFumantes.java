package aula11.L2.Q1;

import aula11.L1.Q3.Voo;
import aula11.L1.Q2.Data;

public class VooFumantes extends Voo {

    private int numCadeirasFumantes;

    public VooFumantes(int numero, Data data, int maxVagas, int cadeirasFumantes) {
        super(numero, data);
        this.ocupadas = new boolean[maxVagas]; 
        this.numCadeirasFumantes = cadeirasFumantes;
    }

    public int maxVagas() { return this.ocupadas.length; }
    public int cadeirasFumantes() { return this.numCadeirasFumantes; }

    public char tipo(int cadeira) {
        if (cadeira > (maxVagas() - numCadeirasFumantes) && cadeira <= maxVagas()) {
            return 'F'; 
        }
        return 'N';
    }
}
