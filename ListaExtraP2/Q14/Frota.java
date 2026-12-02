package ListaExtraP2.Q14;

public class Frota {

    private int[] kmRodados;

    public Frota(int nVeiculos) {
        this.kmRodados = new int[nVeiculos];
    }

    public int getNumeroVeiculos() {return this.kmRodados.length;}
    public int getKm(int cod) {
        if(cod<0||cod>this.kmRodados.length-1) return -1;
        return this.kmRodados[cod];
    }

    public void setKm(int cod, int km) {
        if(cod<0||cod>this.kmRodados.length-1) return;
        this.kmRodados[cod] = km;
    }
}
