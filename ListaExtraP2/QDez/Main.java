package ListaExtraP2.QDez;

public class Main {
    public static void main(String[] args) {
        Fracao f1 = new Fracao(1, 2);
        Fracao f2 = new Fracao(2, -4);
        Fracao f3 = new Fracao(5, 0);

        System.out.println("f2 normalizada (esperado -2/4): " + f2.getNumerador() + "/" + f2.getDenominador());
        System.out.println("f3 normalizada (esperado 0/1): " + f3.getNumerador() + "/" + f3.getDenominador());

        Fracao f4 = new Fracao(2, 4);
        System.out.println("compara 1/2 com 2/4 (esperado 0): " + f1.compara(f4));
        System.out.println("compara 1/2 com -2/4 (esperado 1): " + f1.compara(f2));
        System.out.println("compara -2/4 com 1/2 (esperado -1): " + f2.compara(f1));

        Fracao soma = f1.somar(new Fracao(1, 3));
        System.out.println("soma 1/2 + 1/3 (esperado 5/6): " + soma.getNumerador() + "/" + soma.getDenominador());

        Fracao copia = f1.clone();
        System.out.println("clone (esperado 1/2 e false): " + copia.getNumerador() + "/" + copia.getDenominador() + " | mesmo obj? " + (f1 == copia));
    }
}
