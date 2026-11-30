package ListaExtraP2.Q5;

public class Vendedor {

    private static final double PESO_1 = 2;
    private static final double PESO_2 = 3;
    private static final double PESO_3 = 5;
    private static final double META = 5000;

    private int codigo;
    private String nome;
    private double salarioBase;
    private double[] valorVendas = new double[3];

    public Vendedor(int codigo, String nome, double salarioBase, double venda1, double venda2, double venda3) {
        this.codigo = codigo;
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.valorVendas[0] = venda1;
        this.valorVendas[1] = venda2;
        this.valorVendas[2] = venda3;
    }

    public double mediaVendas() {
        double somaPesos =PESO_1+PESO_2+PESO_3;
        return ((this.valorVendas[0]*PESO_1)+(this.valorVendas[1]*PESO_2)+(this.valorVendas[2]*PESO_3))/somaPesos;
    }

    public double bonus() {
        if(this.mediaVendas()<META) return 0.0;
        return this.mediaVendas()*0.10;
    }

    public double faltaParaMeta(double meta) {
        if(this.mediaVendas()>=meta) return 0.0;
        return meta - this.mediaVendas();
    }
}
