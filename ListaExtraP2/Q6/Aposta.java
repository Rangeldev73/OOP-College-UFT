package ListaExtraP2.Q6;

public class Aposta {

    private static final double PESO_INICIO = 1.5;
    private static final double PESO_FIM = 2.5;

    private Sorteio sorteio;
    private int[] apostados = new int[10];
    private int contAposta;

    public Aposta(Sorteio sorteio) {
        this.sorteio = sorteio;
        this.contAposta = 0;
    }

    public void adicionarNumero(int numero) {
        if(contAposta>9) return;
        this.apostados[contAposta] = numero;
        contAposta++;
    }

    public int acertos() {
        int c = 0;
        for(int i=0;i<this.contAposta;i++) {
            if(this.apostados[i]==sorteio.getNumero(i+1)) c++;
        }
        return c;
    }

    public double pontos() {
        double soma = 0;
        for(int i = 0; i<this.contAposta; i++) {
            if(this.apostados[i]==sorteio.getNumero(i+1)) {
                if(i<5) soma+=PESO_INICIO;
                else soma+=PESO_FIM;
            }
        }
        return soma;
    }

    public double melhor(Aposta outra) {
        if(this.acertos()!=outra.acertos()) return this.acertos()>outra.acertos() ? this.pontos() : outra.pontos();
        if(this.pontos()!=outra.pontos()) return this.pontos()>outra.pontos() ? this.pontos() : outra.pontos();
        return this.pontos();
    }
}
