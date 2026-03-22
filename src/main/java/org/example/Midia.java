package org.example;

abstract class Midia {
    protected String titulo;
    protected int ano;

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String reproduzir();

    public abstract String exibirDetalhes();
}

