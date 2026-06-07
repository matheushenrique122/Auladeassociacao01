package Dominio;

public class Jogador {

    private String nome;

    public void imprimir() {
        System.out.println(this.nome);
    }

    public Jogador(String jogador) {
        this.nome = jogador;
    }

    public String getJogador() {
        return nome;
    }

    public void setJogador(String jogador) {
        this.nome = jogador;
    }
}
