package model;

import interfaces.Identificavel;

public class Produto implements Identificavel {
    private String id;
    private String nome;
    private double precoPadrao;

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
