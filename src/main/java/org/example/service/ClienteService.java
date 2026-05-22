package org.example.service;

import org.example.model.Cliente;
import org.example.repository.ClienteRepository;

import java.util.Collection;

public class ClienteService
{
    ClienteRepository clienteR;

    public ClienteService(ClienteRepository clienteR)
    {
        this.clienteR = clienteR;
    }

    public Cliente criarCliente(Cliente cliente)
    {
        Collection<Cliente> clientes = clienteR.listarCliente();
        for(Cliente clienteCheck : clientes)
        {
            if(clienteCheck.getTelefone().equals(cliente.getTelefone()))
            {
                throw new IllegalArgumentException("Foi encontrado um usuário com o mesmo número de telefone, use outro número.");
            }
        }

        return clienteR.criarCliente(cliente);
    }

    public Cliente listarCliente(Cliente cliente)
    {
        return clienteR.criarCliente(cliente);
    }
}
