package ListaExtraP2.Q19;

public class Main {
    public static void main(String[] args) {
        FolhaBonificada fb = new FolhaBonificada(3, 12);
        fb.setSalario(0, 1000.0);
        fb.setMesAniversario(0, 12);
        fb.setSalario(1, 2000.0);
        fb.setMesAniversario(1, 1);
        fb.setSalario(2, 1500.0);
        fb.setMesAniversario(2, 12);

        fb.bonificarMes(10.0);
        fb.bonificarMes(50.0);

        for(int i=0;i<fb.getNumeroFuncionarios();i++) {
            System.out.println("Func "+i+" | Niver: "+fb.getMesAniversario(i)+" | Salario: "+fb.getSalario(i));
        }

        FolhaBonificada copia = new FolhaBonificada(3);
        copia.copiarFolha(fb);
        System.out.println("Copia Func 0: "+copia.getSalario(0));
    }
}
