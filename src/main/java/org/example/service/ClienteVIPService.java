package org.example.service;

import org.example.model.CadastroCliente;
import org.example.model.GerenciadorFidelidade;
import org.example.model.Notificador;

public class ClienteVIPService implements GerenciadorFidelidade, Notificador, CadastroCliente {
    @Override
    public void cadastrarCliente(String nome, String email){
        System.out.print("VIP: Cadastrando: " + nome);
    }

    @Override
    public String buscarClientePorEmail(String email){
        return "VIP: Encontrado cliente com email: " + email;
    }

    @Override
    public void enviarNotificacao(String email, String mensagem){
        System.out.print("VIP: Enviando notificação para: " + email);
    }

    @Override
    public void aplicarDescontoVIP(String email, double percentual){
        System.out.println("VIP: Aplicando " + percentual + "% de desconto para " + email);
    }
}
