package org.example;

import org.example.model.CadastroCliente;
import org.example.model.GerenciadorFidelidade;
import org.example.model.Notificador;
import org.example.service.ClienteComumService;
import org.example.service.ClienteVIPService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Informe seu tipo de cliente: ");
        System.out.println("1 - COMUM");
        System.out.println("2 - VIP");
        int tipoCliente = leia.nextInt();
        leia.nextLine();

        System.out.println("Digite o seu nome: ");
        String nome = leia.nextLine();

        System.out.println("Digite o seu email: ");
        String email = leia.nextLine();

        CadastroCliente cadastro;

        if(tipoCliente == 1){
            cadastro = new ClienteComumService();
        }else{
            cadastro = new ClienteVIPService();
        }

        cadastro.cadastrarCliente(nome, email);
        System.out.println("");
        System.out.println(cadastro.buscarClientePorEmail(email));

        if(cadastro instanceof ClienteVIPService){
            Notificador notificador = (Notificador) cadastro;
            GerenciadorFidelidade fidelidade = (GerenciadorFidelidade) cadastro;

            notificador.enviarNotificacao(email, "Bem vindo cliente VIP!");
            System.out.println("");
            fidelidade.aplicarDescontoVIP(email, 20);

        }
    }
}