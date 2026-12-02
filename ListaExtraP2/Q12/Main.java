package ListaExtraP2.Q12;

public class Main {
    public static void main(String[] args) {
        ListaNomesOrdenada l1 = new ListaNomesOrdenada(0);
        l1.insert("Carlos");
        l1.insert("ana");
        l1.insert("ANA");
        l1.insert(null);
        l1.insert("Bruno");
        l1.insert("Daniel");

        ListaNomesOrdenada l2 = new ListaNomesOrdenada(2);
        l2.insert("bruno");
        l2.insert("Eduardo");

        System.out.print("l1 ordenada: ");
        for(int i=0;i<l1.size();i++) System.out.print(l1.get(i) + " ");

        ListaNomesOrdenada dif = l1.diferenca(l2);
        System.out.print("\nDiferenca l1 - l2 (esperado ana Carlos Daniel): ");
        for(int i=0;i<dif.size();i++) System.out.print(dif.get(i) + " ");

        System.out.println("\nRemoveu 'CARLOS'? " + l1.remove("CARLOS"));
        System.out.print("l1 apos remocao: ");
        for(int i=0;i<l1.size();i++) System.out.print(l1.get(i) + " ");
    }
}
