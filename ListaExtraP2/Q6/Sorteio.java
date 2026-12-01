package ListaExtraP2.Q6;

public class Sorteio {

    public int[] sortedNumbers;

    public Sorteio(int[] numbers) {
        this.sortedNumbers = numbers.clone();
    }

    public int getNumero(int posicao) {
        if(posicao<1||posicao>10) return -1;
        return this.sortedNumbers[posicao-1];
    }
}
