package ListaExtraP2.Q4;

public class Estoque {

    private int[] quantidades;

    public Estoque(int nProdutos) {
        if(nProdutos<=0) this.quantidades = new int[1];
        else this.quantidades = new int[nProdutos];
    }

    public int getNumeroProdutos() {return this.quantidades.length;}

    public int getQuantidade(int codigo) {
        if(codigo<0||codigo>=this.quantidades.length) return -1;
        return this.quantidades[codigo];
    }

    public void setQuantidade(int codigo, int qtd) {
        if(codigo<0||codigo>=this.quantidades.length) return;
        this.quantidades[codigo] = qtd;
    }
}
