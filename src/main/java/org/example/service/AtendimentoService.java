package org.example.service;

import org.example.model.StatusAtendimento;
import org.example.repository.AtendimentoRepository;
import org.example.model.Atendimento;

import java.util.Collection;

public class AtendimentoService
{
    AtendimentoRepository atendimentoR;

    public AtendimentoService(AtendimentoRepository atendimentoR)
    {
        this.atendimentoR = atendimentoR;
    }

    public Atendimento criarAtendimento(Atendimento atendimento)
    {

        if (atendimento.getPet() == null)
        {
            throw new IllegalArgumentException("O atendimento deve ter um pet");
        }
        else if(atendimento.getValor() <= 0)
        {
            throw new IllegalArgumentException("O valor do atendimento deve ser maior que 0");
        }
        else if(atendimento.getStatus() == null)
        {
            throw new IllegalArgumentException("O status do atendimento deve ser preenchido");
        }

        return atendimentoR.criarAtendimento(atendimento);
    }

    public void cancelarAtendimento(Atendimento atendimento)
    {
        StatusAtendimento status = atendimento.getStatus();
        if(status.equals(StatusAtendimento.FINALIZADO))
        {
            throw new IllegalArgumentException("Esse atendimento já foi finalizado.");
        }

        //return atendimentoR.cancelarAtendimento;
    }

    public void finalizarAtendimento(Atendimento atendimento)
    {
        StatusAtendimento status = atendimento.getStatus();

        if(status.equals(StatusAtendimento.CANCELADO))
        {
            throw new IllegalArgumentException("Esse atendimento já foi finalizado.");
        }

        //return atendimentoR.finalizarAtendimento;
    }


    public Collection<Atendimento> atendimentoLista()
    {
        return atendimentoR.listarAtendimento();
    }

    public Atendimento atualizarStatus(Integer id, StatusAtendimento status)
    {
        return atendimentoR.atualizarStatus(id, status);
    }

}
