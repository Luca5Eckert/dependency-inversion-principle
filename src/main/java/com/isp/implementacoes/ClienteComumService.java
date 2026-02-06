package com.isp.implementacoes;

import com.isp.interfaces.CadastradorDeClientes;

public class ClienteComumService implements CadastradorDeClientes {

    @Override
    public void cadastrarCliente(String nome, String email) {
        System.out.println("COMUM: Cadastrando " + nome);
    }

    @Override
    public String buscarClientePorEmail(String email) {
        return "COMUM: Encontrado cliente com email " + email;
    }

}