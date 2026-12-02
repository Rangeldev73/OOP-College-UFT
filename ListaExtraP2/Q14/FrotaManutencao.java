package ListaExtraP2.Q14;

public class FrotaManutencao extends Frota {

    private int[] mRevisao;
    private int mesCorrente;

    public FrotaManutencao(int nVeiculos, int mesCorrente) {
        super(nVeiculos);
        this.mRevisao = new int[nVeiculos];
        for(int i=0;i<nVeiculos;i++) this.mRevisao[i] = 1;
        if(mesCorrente>=1&&mesCorrente<=12) this.mesCorrente = mesCorrente;
        else this.mesCorrente = 1;
    }

    public FrotaManutencao(int nVeiculos) {
        this(nVeiculos, 1);
    }

    public int getMesRevisao(int cod) {
        if(cod<0||cod>this.mRevisao.length-1) return -1;
        return this.mRevisao[cod];
    }

    public void setMesRevisao(int cod, int mes) {
        if(cod<0||cod>this.mRevisao.length-1) return;
        if(mes<1||mes>12) return;
        this.mRevisao[cod] = mes;
    }

    public void realizarRevisaoMensal() {
        for(int i=0;i<this.mRevisao.length;i++) {
            if(this.mRevisao[i]==this.mesCorrente) this.setKm(i, 0);
        }
        if(this.mesCorrente<12) this.mesCorrente++;
        else this.mesCorrente=1;
    }

    public void sincronizar(FrotaManutencao outra) {
        if(outra==null||this.getNumeroVeiculos()!=outra.getNumeroVeiculos()) return;
        for(int i=0;i<this.getNumeroVeiculos();i++) {
            this.setKm(i, outra.getKm(i));
            this.setMesRevisao(i, outra.getMesRevisao(i));
        }
    }
}
