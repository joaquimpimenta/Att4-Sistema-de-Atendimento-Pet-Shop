package org.example.repository;

import org.example.model.Cliente;

import java.util.Collection;
import java.util.HashMap;

public class ClienteRepository {

    private HashMap<Integer, Cliente> clienteRepository = new HashMap<>();

    public Cliente criarCliente(Cliente cliente){
        return clienteRepository.put(cliente.getId(), cliente);
    }

    public Collection<Cliente> listarCliente(){
        return clienteRepository.values();
    }
}
