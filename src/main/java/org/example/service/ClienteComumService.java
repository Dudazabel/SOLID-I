package org.example.service;

import org.example.model.CadastroCliente;

public class ClienteComumService implements CadastroCliente {

    @Override
    public void cadastrarCliente(String nome, String email) {
        System.out.print("COMUM: Cadastrando " + nome);
    }

    @Override
    public String buscarClientePorEmail(String email){
        return "COMUM: Encontrado cliente com email " + email;
    }
}
