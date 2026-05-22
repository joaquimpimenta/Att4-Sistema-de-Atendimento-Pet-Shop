package org.example.model;

public class Pet {

    private Integer id;
    private String especie;
    private String nome;
    private Cliente cliente;

    public Pet(){}

    public Pet(Integer id, String especie, String nome, Cliente cliente){
        this.id = id;
        this.especie = especie;
        this.nome = nome;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
}
