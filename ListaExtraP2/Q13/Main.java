package ListaExtraP2.Q13;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        OnibusLeito bus = new OnibusLeito(105, new Date(), 10, 4);
        bus.ocupa(1);
        bus.ocupa(9);

        System.out.println("Total (esperado 10): " + bus.maxPoltronas());
        System.out.println("Leito (esperado 4): " + bus.qtdPoltronasLeito());
        System.out.println("Tipo 6 (esperado C): " + bus.tipo(6));
        System.out.println("Tipo 7 (esperado L): " + bus.tipo(7));
        System.out.println("Vagas livres (esperado 8): " + bus.vagas());

        OnibusLeito copia = bus.clone();
        copia.ocupa(2);
        System.out.println("Vagas original (esperado 8): " + bus.vagas());
        System.out.println("Vagas copia (esperado 7): " + copia.vagas());
    }
}
