package ListaExtraP2.Q11;

public class SenhaCofre {

    private int[] digitos;

    public SenhaCofre(int[] digitos) {
        if(digitos.length==6) this.digitos = digitos.clone();
    }

    public int getDigito(int pos) {
        if(pos<1||pos>this.digitos.length) return -1;
        return this.digitos[pos-1];
    }
}
