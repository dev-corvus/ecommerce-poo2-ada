package model;

import interfaces.Identificavel;

public class Produto implements Identificavel {
    private final String id;
    private final String nome;
    private final double precoPadrao;

    public Produto(String id, String nome, double precoPadrao) {
        this.id = id;
        this.nome = nome;
        this.precoPadrao = precoPadrao;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoPadrao() {
        return precoPadrao;
    }
}
