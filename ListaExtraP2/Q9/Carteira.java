package ListaExtraP2.Q9;

public class Carteira {

    private double[] saldos;

    public Carteira(int nAplicacoes) {
        if(nAplicacoes<=0) this.saldos = new double[1];
        else this.saldos = new double[nAplicacoes];
    }

    public int getNumeroAplicacoes() {return this.saldos.length;}

    public double getSaldo(int cod) {
        if(cod<0||cod>=this.getNumeroAplicacoes()) return -1;
        return this.saldos[cod];
    }

    public void setSaldo(int cod, double valor) {
        if(cod<0||cod>=this.getNumeroAplicacoes()) return;
        this.saldos[cod] = valor;
    }
}
