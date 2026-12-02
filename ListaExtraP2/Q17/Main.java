package ListaExtraP2.Q17;

public class Main {
    public static void main(String[] args) {
        FilaTamanhoOrdenado f1 = new FilaTamanhoOrdenado(0);
        f1.insert("casa");
        f1.insert("sol");
        f1.insert("amor");
        f1.insert("pe");

        FilaTamanhoOrdenado f2 = new FilaTamanhoOrdenado(2);
        f2.insert("lua");
        f2.insert("bola");
        f2.insert("ar");

        FilaTamanhoOrdenado f3 = f1.merge(f2);
        System.out.println("Size merge: "+f3.size());
        for(int i=0;i<f3.size();i++) System.out.print(f3.get(i)+" ");
        System.out.println();

        while(f3.size()>0) System.out.println("Removido: "+f3.removerPrimeiro());
        System.out.println("Vazio: "+f3.removerPrimeiro());
    }
}
