package ListaExtraP2.Q16;

public class AvaliacaoRedacao {


    private static final double PESO_INICIO  = 1.5;
    private static final double PESO_FIM  = 2.5;

    private GabaritoRedacao gabaritoRedacao;
    private int[] notasAluno;
    private int cursor;

    public AvaliacaoRedacao(GabaritoRedacao gabaritoRedacao) {
        this.gabaritoRedacao = gabaritoRedacao;
        this.notasAluno = new int[5];
        this.cursor = 0;
    }

    public void registrarNota(int nota) {
        if(cursor>4) return;
        this.notasAluno[cursor++] = nota;
    }

    public int competenciasAtingidas() {
        int c=0;
        for(int i=0;i<this.notasAluno.length;i++) {
            if(this.notasAluno[i]>=(double)(gabaritoRedacao.notaMaxima(i+1)*0.60)) c++;
        }
        return c;
    }

    public double notaFinal() {
        double somaPesos = PESO_INICIO*3+PESO_FIM*2;
        return ((this.notasAluno[0]*PESO_INICIO)+(this.notasAluno[1]*PESO_INICIO)+(this.notasAluno[2]*PESO_INICIO)
            +(this.notasAluno[3]*PESO_FIM)+(this.notasAluno[4]*PESO_FIM))/somaPesos;
    }

    public double melhor(AvaliacaoRedacao outra) {
        if(this.competenciasAtingidas()!=outra.competenciasAtingidas())
            return this.competenciasAtingidas()>outra.competenciasAtingidas() ? this.notaFinal() : outra.notaFinal();
        if(this.notaFinal()!=outra.notaFinal()) return this.notaFinal()>outra.notaFinal() ? this.notaFinal() : outra.notaFinal();
        return this.notaFinal();
    }
}
