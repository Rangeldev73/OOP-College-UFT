package ListaExtraP2.Q9;

public class Main {
    public static void main(String[] args) {
        CarteiraRendimentos c1 = new CarteiraRendimentos(2, 30);
        c1.setSaldo(0, 1000.0);
        c1.setDiaAniversario(0, 30);
        c1.setSaldo(1, 500.0);
        c1.setDiaAniversario(1, 1);

        c1.render(10.0);
        System.out.println("Apos dia 30 -> App 0 (esperado 1100.0): " + c1.getSaldo(0));
        System.out.println("Apos dia 30 -> App 1 (esperado 500.0): " + c1.getSaldo(1));

        c1.render(10.0);
        System.out.println("Apos dia 1 -> App 1 (esperado 550.0): " + c1.getSaldo(1));

        CarteiraRendimentos c2 = new CarteiraRendimentos(2);
        c2.setSaldo(0, 200.0);
        c2.setSaldo(1, 300.0);

        c1.mesclar(c2);
        System.out.println("Apos mesclar -> App 0 (esperado 1300.0): " + c1.getSaldo(0));
        System.out.println("Apos mesclar -> App 1 (esperado 850.0): " + c1.getSaldo(1));
    }
}
