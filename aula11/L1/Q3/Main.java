package aula11.L1.Q3;

import aula11.L1.Q2.Data;

public class Main {
    public static void main(String[] args) {
        Data dataVoo = new Data(15, 10, 2026);
        Voo v1 = new Voo(1024, dataVoo);

        System.out.println("=== VOO COMUM ===");
        System.out.println("Voo nº: " + v1.getVoo());
        System.out.println("Data: " + v1.getData().getDia() + "/" + v1.getData().getMes() + "/" + v1.getData().getAno());
        System.out.println("Vagas livres iniciais: " + v1.vagas());
        System.out.println("Próxima cadeira livre: " + v1.proximoLivre());

        // Testando ocupação
        System.out.println("\nOcupando cadeira 1: " + v1.ocupa(1)); 
        System.out.println("Tentando ocupar cadeira 1 de novo: " + v1.ocupa(1)); 
        System.out.println("Cadeira 1 está ocupada? " + v1.verifica(1)); 
        System.out.println("Cadeira 2 está ocupada? " + v1.verifica(2)); 
        
        System.out.println("\nPróxima cadeira livre agora: " + v1.proximoLivre()); 
        System.out.println("Vagas livres restantes: " + v1.vagas()); 
    }
}
