package ListaExtraP2.Q5;

public class Main {
    public static void main(String[] args) {
        Vendedor v1 = new Vendedor(1, "Ana", 2500.0, 3000.0, 4000.0, 5000.0);
        System.out.println("=== Vendedor 1 ===");
        System.out.println("Media (esperado 4300.0): " + v1.mediaVendas());
        System.out.println("Bonus (esperado 0.0): " + v1.bonus());
        System.out.println("Falta para 5000 (esperado 700.0): " + v1.faltaParaMeta(5000.0));

        Vendedor v2 = new Vendedor(2, "Carlos", 2500.0, 5000.0, 6000.0, 7000.0);
        System.out.println("\n=== Vendedor 2 ===");
        System.out.println("Media (esperado 6300.0): " + v2.mediaVendas());
        System.out.println("Bonus (esperado 630.0): " + v2.bonus());
        System.out.println("Falta para 5000 (esperado 0.0): " + v2.faltaParaMeta(5000.0));
    }
}
