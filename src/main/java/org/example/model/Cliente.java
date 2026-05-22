package org.example.model;

import java.awt.print.PrinterGraphics;

public class Cliente {

    private Integer id;
    private String nome;
    private String telefone;

    private Integer contador = 1;

    public Cliente(){}

    public Cliente(Long id, String nome, String telefone){
        this.id = contador++;
        this.nome = nome;
        this.telefone = telefone;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
