package ListaExtraP2.Q19;

public class FolhaPagamento {

    private double[] salarios;

    public FolhaPagamento(int nFuncionarios) {
        if(nFuncionarios<=0) this.salarios = new double[1];
        else this.salarios = new double[nFuncionarios];
    }

    public int getNumeroFuncionarios() {return this.salarios.length;}

    public double getSalario(int cod) {
        if(cod<0||cod>=this.getNumeroFuncionarios()) return -1;
        return this.salarios[cod];
    }

    public void setSalario(int cod, double valor) {
        if(cod<0||cod>=this.getNumeroFuncionarios()) return;
        this.salarios[cod] = valor;
    }
}
