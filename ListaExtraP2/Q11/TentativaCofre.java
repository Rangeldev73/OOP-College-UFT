package ListaExtraP2.Q11;

public class TentativaCofre {

    private static final double PESO_INICIO = 1.0;
    private static final double PESO_FIM = 2.0;

    private SenhaCofre senha;
    private int[] tentativa;
    private int pos;

    public TentativaCofre(SenhaCofre senha) {
        this.senha = senha;
        this.tentativa = new int[6];
        this.pos = 0;
    }

    public void digitar(int digito) {
        if(this.pos>=6) return;
        this.tentativa[this.pos++] = digito;
    }

    public int acertos() {
        int c=0;
        for(int i=0;i<this.pos;i++) {
            if(this.tentativa[i]==this.senha.getDigito(i+1)) c++;
        }
        return c;
    }

    public boolean abriu() {
        return this.acertos()==6;
    }

    public double pontuacao() {
        double soma=0;
        for(int i=0;i<this.pos;i++) {
            if(this.tentativa[i]==this.senha.getDigito(i+1)) {
                if(i<3) soma+=PESO_INICIO;
                else soma+=PESO_FIM;
            }
        }
        return soma;
    }

    public double melhor(TentativaCofre outra) {
        if(this.acertos()!=outra.acertos()) return this.acertos()>outra.acertos() ? this.pontuacao() : outra.pontuacao();
        if(this.pontuacao()!=outra.pontuacao()) return this.pontuacao()>outra.pontuacao() ? this.pontuacao() : outra.pontuacao();
        return this.pontuacao();
    }
}
