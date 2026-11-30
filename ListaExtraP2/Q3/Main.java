package ListaExtraP2.Q3;

public class Main {
    public static void main(String[] args) {
        ConjuntoInteiros c1 = new ConjuntoInteiros(0);
        c1.inserir(10);
        c1.inserir(20);
        c1.inserir(10);
        c1.inserir(30);

        ConjuntoInteiros c2 = new ConjuntoInteiros(2);
        c2.inserir(20);
        c2.inserir(40);
        c2.inserir(50);

        ConjuntoInteiros c3 = c1.uniao(c2);

        System.out.println("Tamanho c1 (esperado 3): " + c1.tamanho());
        System.out.println("Tamanho c2 (esperado 3): " + c2.tamanho());
        System.out.println("Tamanho uniao c3 (esperado 5): " + c3.tamanho());
        System.out.println("c3 contem 40? " + c3.contem(40));
        System.out.println("c3 contem 99? " + c3.contem(99));
    }
}
