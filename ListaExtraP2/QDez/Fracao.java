package ListaExtraP2.QDez;

public class Fracao {

    private int numerador;
    private int denominador;

    public Fracao(int numerador, int denominador) {
        if(denominador==0) {
            this.numerador = 0;
            this.denominador = 1;
        }
        else if(denominador<0) {
            this.numerador = -numerador;
            this.denominador = -denominador;
        }
        else {
            this.numerador = numerador;
            this.denominador = denominador;
        }
    }

    public int getNumerador() {return this.numerador;}
    public int getDenominador() {return this.denominador;}

    public int compara(Fracao outra) {
        if(this.numerador*outra.denominador==outra.numerador*this.denominador) return 0;
        else if(this.numerador*outra.denominador>outra.numerador*this.denominador) return 1;
        return -1;
    }

    public Fracao somar(Fracao outra) {
        int nNumerador = (this.numerador*outra.denominador+outra.numerador*this.denominador);
        int nDenominador = (this.denominador*outra.denominador);
        return new Fracao(nNumerador, nDenominador);
    }

    @Override
    public Fracao clone() {return new Fracao(numerador, denominador);}
}
