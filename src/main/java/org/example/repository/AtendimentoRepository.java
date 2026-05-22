package org.example.repository;

import org.example.model.Atendimento;
import org.example.model.StatusAtendimento;

import java.util.Collection;
import java.util.HashMap;

public class AtendimentoRepository {

    private HashMap<Long, Atendimento> atendimentoRepository = new HashMap<>();

    public Atendimento criarAtendimento(Atendimento atendimento){
        return atendimentoRepository.put(atendimento.getId(), atendimento);
    }

    public Collection<Atendimento> listarAtendimento(){
        return atendimentoRepository.values();
    }

    public Atendimento buscarPorId(Integer id){

        Atendimento atendimento = atendimentoRepository.get(id);
        atendimentoRepository.remove(id);
        return atendimento;
    }

    public Atendimento atualizarStatus(Integer id, StatusAtendimento status){

        Atendimento atendimento = atendimentoRepository.get(id);
        atendimento.setStatus(status);
        return atendimento;
    }
}