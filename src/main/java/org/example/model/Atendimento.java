package org.example.model;

public class Atendimento {

    private Long id;
    private Pet pet;
    private String servico;
    private double valor;
    private StatusAtendimento status;

    public Atendimento(){}

    public Atendimento(Long id, Pet pet, double valor, boolean status){
        this.id = id;
        this.pet = pet;
        this.servico = servico;
        this.valor = valor;
        this.status = StatusAtendimento.AGENDADO;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public StatusAtendimento getStatus() {
        return status;
    }

    public void setStatus(StatusAtendimento status) {
        this.status = status;
    }
}
