package ListaExtraP2.Q8;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        EstacionamentoVip vip = new EstacionamentoVip("Centro", new Date(), 10, 3);
        System.out.println("Total: " + vip.maxVagas());
        System.out.println("VIPs: " + vip.qtdVagasVip());
        System.out.println("Vaga 2: " + vip.tipo(2));
        System.out.println("Vaga 5: " + vip.tipo(5));
        vip.estacionar(1);
        System.out.println("Livres: " + vip.vagasLivres());
        System.out.println("Proxima livre: " + vip.proximaLivre());
    }
}
