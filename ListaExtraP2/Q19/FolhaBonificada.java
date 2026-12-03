package ListaExtraP2.Q19;

public class FolhaBonificada extends FolhaPagamento {

    private int[] aniversarios;
    private int mesCorrente;

    public FolhaBonificada(int nFuncionarios) {
        this(nFuncionarios, 1);
    }

    public FolhaBonificada(int nFuncionarios, int mesCorrente) {
        super(nFuncionarios);
        this.aniversarios = new int[this.getNumeroFuncionarios()];
        if(mesCorrente<1||mesCorrente>12) this.mesCorrente = 1;
        else this.mesCorrente = mesCorrente;
    }

    public int getMesAniversario(int cod) {
        if(cod<0||cod>=this.aniversarios.length) return -1;
        return this.aniversarios[cod];
    }

    public void setMesAniversario(int cod, int mes) {
        if(cod<0||cod>=this.aniversarios.length||mes<1||mes>12) return;
        this.aniversarios[cod] = mes;
    }

    public void bonificarMes(double percentual) {
        for(int i=0;i<this.aniversarios.length;i++) {
            if(this.aniversarios[i]==this.mesCorrente) {
                double valorAtual = this.getSalario(i);
                this.setSalario(i, valorAtual+(valorAtual*(percentual/100)));
            }
        }
        if(this.mesCorrente<12) this.mesCorrente++;
        else this.mesCorrente = 1;
    }

    public void copiarFolha(FolhaBonificada outra) {
        if(this.getNumeroFuncionarios()!=outra.getNumeroFuncionarios()) return;
        for(int i=0;i<this.getNumeroFuncionarios();i++) {
            this.aniversarios[i] = outra.aniversarios[i];
            this.setSalario(i, outra.getSalario(i));
        }
    }
}
