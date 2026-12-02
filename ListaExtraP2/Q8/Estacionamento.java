package ListaExtraP2.Q8;

import java.util.Date;

public class Estacionamento {

    protected boolean[] vagas = new boolean[50];
    private String nome;
    private Date data;

    public Estacionamento(String nome, Date data) {
        this.nome = nome;
        this.data = data;
    }

    public int proximaLivre() {
        for(int i=0;i<vagas.length;i++) {
            if(!vagas[i]) return i+1;
        }
        return -1;
    }

    public boolean verifica(int vaga) {
        if(vaga<1||vaga>this.vagas.length) return false;
        return !vagas[vaga-1];
    }

    public boolean estacionar(int vaga) {
        if(vaga<1||vaga>this.vagas.length) return false;
        if(this.vagas[vaga-1]) return false;
        this.vagas[vaga-1] = true;
        return true;
    }

    public boolean sair(int vaga) {
        if(vaga<1||vaga>this.vagas.length) return false;
        if(!this.vagas[vaga-1]) return false;
        this.vagas[vaga-1] = false;
        return true;
    }

    public int vagasLivres() {
        int c=0;
        for(int i=0;i<this.vagas.length;i++) {
            if(!this.vagas[i]) c++;
        }
        return c;
    }
}
