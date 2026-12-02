package ListaExtraP2.Q9;

public class CarteiraRendimentos extends Carteira {

    private int diaAtual;
    private int[] diaAniversario;

    public CarteiraRendimentos(int nAplicacoes) {
        super(nAplicacoes);
        this.diaAniversario = new int[this.getNumeroAplicacoes()];
        this.diaAtual = 1;
    }

    public CarteiraRendimentos(int nAplicacoes, int diaAtual) {
        super(nAplicacoes);
        this.diaAniversario = new int[this.getNumeroAplicacoes()];
        this.diaAtual = (diaAtual>=1&&diaAtual<=30) ? diaAtual : 1;
    }

    public int getDiaAniversario(int cod) {
        if(cod<0||cod>=this.getNumeroAplicacoes()) return -1;
        return this.diaAniversario[cod];
    }

    public void setDiaAniversario(int cod, int dia) {
        if(cod<0||cod>=this.getNumeroAplicacoes()||dia<1||dia>30) return;
        this.diaAniversario[cod] = dia;
    }

    public void render(double taxaPercentual) {
        for(int i=0;i<this.getNumeroAplicacoes();i++) {
            if(this.getDiaAniversario(i)==this.diaAtual) {
                this.setSaldo(i,this.getSaldo(i)+(this.getSaldo(i)*(taxaPercentual/100.0)));
            }
        }
        if(this.diaAtual<30) this.diaAtual++;
        else this.diaAtual=1;
    }

    public void mesclar(CarteiraRendimentos outra) {
        if(outra==null||this.getNumeroAplicacoes()!=outra.getNumeroAplicacoes()) return;
        for(int i=0;i<this.getNumeroAplicacoes();i++) {
            this.setSaldo(i,this.getSaldo(i)+outra.getSaldo(i));
        }
    }
}
