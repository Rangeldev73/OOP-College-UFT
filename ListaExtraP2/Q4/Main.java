package ListaExtraP2.Q4;

public class Main {
    public static void main(String[] args) {
        EstoquePerecivel e1 = new EstoquePerecivel(3, 11);
        e1.setQuantidade(0, 50);
        e1.setValidade(0, 11);

        e1.setQuantidade(1, 30);
        e1.setValidade(1, 12);

        e1.setQuantidade(2, 20);
        e1.setValidade(2, 2);

        e1.passarMes();
        System.out.println("Apos 1o passarMes (mes 11 -> 12):");
        System.out.println("Prod 0 qtd (esperado 0): " + e1.getQuantidade(0));
        System.out.println("Prod 1 qtd (esperado 30): " + e1.getQuantidade(1));

        e1.passarMes();
        System.out.println("\nApos 2o passarMes (mes 12 -> 1):");
        System.out.println("Prod 1 qtd (esperado 0): " + e1.getQuantidade(1));
        System.out.println("Prod 2 qtd (esperado 20): " + e1.getQuantidade(2));

        EstoquePerecivel e2 = new EstoquePerecivel(3);
        e2.copiarDe(e1);
        System.out.println("\nCopia e2 Prod 2 -> Qtd: " + e2.getQuantidade(2) + " | Validade: " + e2.getValidade(2));
    }
}
