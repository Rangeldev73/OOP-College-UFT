package ListaExtraP2.Q18;

import aula11.L1.Q2.Data;

public class Main {
    public static void main(String[] args) {
        HotelLuxo hl = new HotelLuxo("Palace", new Data(2, 12, 2026), 10, 3);
        System.out.println("Max: "+hl.maxQuartos()+" | Coberturas: "+hl.qtdCobertura()+" | Vagas: "+hl.vagas());

        hl.reservar(1);
        hl.reservar(8);
        System.out.println("Proximo livre: "+hl.proximoLivre()+" | Vagas: "+hl.vagas());
        System.out.println("Cat Q1 (reservado): "+hl.categoria(1)+" | Cat Q8 (reservado): "+hl.categoria(8));
        System.out.println("Cat Q7: "+hl.categoria(7)+" | Cat Q11: "+hl.categoria(11));

        HotelLuxo copia = hl.clone();
        copia.reservar(2);
        System.out.println("Original Q2: "+hl.verifica(2)+" | Copia Q2: "+copia.verifica(2));
    }
}
