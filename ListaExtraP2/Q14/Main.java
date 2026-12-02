package ListaExtraP2.Q14;

public class Main {
    public static void main(String[] args) {
        FrotaManutencao f1 = new FrotaManutencao(3, 12);
        f1.setKm(0, 5000);
        f1.setKm(1, 12000);
        f1.setKm(2, 8000);

        f1.setMesRevisao(0, 12);
        f1.setMesRevisao(1, 1);
        f1.setMesRevisao(2, 12);

        f1.realizarRevisaoMensal();
        System.out.println("Após revisão mês 12 -> v0: "+f1.getKm(0)+", v1: "+f1.getKm(1)+", v2: "+f1.getKm(2));

        f1.realizarRevisaoMensal();
        System.out.println("Após revisão mês 1 -> v0: "+f1.getKm(0)+", v1: "+f1.getKm(1)+", v2: "+f1.getKm(2));

        FrotaManutencao f2 = new FrotaManutencao(3);
        f1.setKm(0, 3500);
        f2.sincronizar(f1);
        System.out.println("F2 sincronizada -> v0 km: "+f2.getKm(0)+", v0 mes: "+f2.getMesRevisao(0));
    }
}
