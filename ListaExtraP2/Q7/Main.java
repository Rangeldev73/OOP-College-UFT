package ListaExtraP2.Q7;

public class Main {
    public static void main(String[] args) {
        VetorInteirosOrdenado v1 = new VetorInteirosOrdenado(0);
        v1.insert(30);
        v1.insert(10);
        v1.insert(20);
        v1.insert(20);

        VetorInteirosOrdenado v2 = new VetorInteirosOrdenado(2);
        v2.insert(25);
        v2.insert(20);
        v2.insert(10);
        v2.insert(40);

        System.out.print("v1 ordenado: ");
        for (int i = 0; i < v1.size(); i++) System.out.print(v1.get(i) + " ");

        VetorInteirosOrdenado inter = v1.intersecao(v2);
        System.out.print("\nIntersecao (esperado 10 20): ");
        for (int i = 0; i < inter.size(); i++) System.out.print(inter.get(i) + " ");

        System.out.println("\nRemoveu 20? " + v1.remove(20));
        System.out.println("Removeu 99? " + v1.remove(99));
        System.out.print("v1 apos remover um 20: ");
        for (int i = 0; i < v1.size(); i++) System.out.print(v1.get(i) + " ");
    }
}
