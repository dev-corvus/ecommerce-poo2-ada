package model;

import interfaces.Identificavel;

public class Cliente implements Identificavel {
    private String id;
    private String nome;
    private String documento;
    private String dataCadastro;

    public Cliente(String id, String nome, String documento,  String dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
