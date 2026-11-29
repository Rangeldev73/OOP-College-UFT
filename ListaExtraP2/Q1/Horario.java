package ListaExtraP2.Q1;

public class Horario {

    private int hora;
    private int minuto;
    private int segundo;

    public Horario(int hora, int minuto, int segundo) {
        if(isTimeValid(hora, minuto, segundo)) {
            this.hora = hora;
            this.minuto = minuto;
            this.segundo = segundo;
        }
        else {
            this.hora = 0;
            this.minuto = 0;
            this.segundo = 0;
        }
    }

    private static boolean isTimeValid(int h, int m, int s) {
        return (h >= 0 && h <= 23) && (m >= 0 && m <= 59) && (s >= 0 && s <= 59);
    }

    public int getHora() {return this.hora;}
    public int getMinuto() {return this.minuto;}
    public int getSegundo() {return this.segundo;}

    public int compara(Horario outro) {
        if(this.toString().equals(outro.toString())) return 0;
        if(this.hora!=outro.hora) return this.hora>outro.hora ? 1 : -1;
        if(this.minuto!=outro.minuto) return this.minuto>outro.minuto ? 1 : -1;
        return this.segundo>outro.segundo ? 1 : -1;
    }

    @Override
    public Horario clone() {
        return new Horario(hora, minuto, segundo);
    }

    @Override
    public String toString() {return String.format("%02d:%02d:%02d",this.hora,this.minuto,this.segundo);}
}
