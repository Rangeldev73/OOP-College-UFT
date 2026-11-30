package ListaExtraP2.Q4;

public class EstoquePerecivel extends Estoque {

    private int[] validades;
    private int currMes;

    public EstoquePerecivel(int nProdutos, int currMes) {
        super(nProdutos);
        this.validades = new int[this.getNumeroProdutos()];
        this.currMes = (currMes >= 1 && currMes <= 12) ? currMes : 1;
    }

    public EstoquePerecivel(int nProdutos) {
        this(nProdutos, 1);
    }

    public int getValidade(int codigo) {
        if(codigo<0||codigo>=this.validades.length) return -1;
        return this.validades[codigo];
    }

    public void setValidade(int codigo, int mes) {
        if(codigo<0||codigo>=this.validades.length||mes<1||mes>12) return;
        this.validades[codigo] = mes;
    }

    public void passarMes() {
        for(int i=0;i<this.validades.length;i++) {
            if(this.validades[i]==this.currMes) this.setQuantidade(i, 0);
        }
        if(this.currMes==12) this.currMes=1;
        else this.currMes++;
    }

    public void copiarDe(EstoquePerecivel outro) {
        if(outro==null||this.getNumeroProdutos()!=outro.getNumeroProdutos()) return;
        for(int i=0;i<this.getNumeroProdutos();i++) {
            this.setQuantidade(i, outro.getQuantidade(i));
            this.setValidade(i, outro.getValidade(i));
        }
    }
}
