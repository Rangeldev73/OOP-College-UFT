package aula11.L1.Q2;

public class Main {
    public static void main(String[] args) {
        //ano bissexto
        Data d1 = new Data(29, 2, 2024);
        System.out.println("=== DATA 1 (Válida / Bissexta) ===");
        System.out.println("Data: " + d1.getDia() + "/" + d1.getMes() + "/" + d1.getAno());
        System.out.println("Mês por extenso: " + d1.getMesExtenso());
        System.out.println("É bissexto? " + d1.isBissexto());

        //inválida
        Data d2 = new Data(31, 4, 2026);
        System.out.println("\n=== DATA 2 (Inválida -> Padrão 01/01/0001) ===");
        System.out.println("Data: " + d2.getDia() + "/" + d2.getMes() + "/" + d2.getAno());
        System.out.println("Mês por extenso: " + d2.getMesExtenso());
        System.out.println("É bissexto? " + d2.isBissexto());

        //clone()
        Data d3 = d1.clone();
        System.out.println("\n=== DATA 3 (Clone da Data 1) ===");
        System.out.println("Data clonada: " + d3.getDia() + "/" + d3.getMes() + "/" + d3.getAno());

        //compara()
        System.out.println("\n=== COMPARAÇÕES ===");
        System.out.println("d1 vs d3 (iguais): " + d1.compara(d3)); 
        System.out.println("d1 vs d2 (d1 maior): " + d1.compara(d2)); 
        System.out.println("d2 vs d1 (d2 menor): " + d2.compara(d1)); 
    }
}
