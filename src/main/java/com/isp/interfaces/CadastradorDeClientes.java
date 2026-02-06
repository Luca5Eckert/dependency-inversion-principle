package com.isp.interfaces;

public interface CadastradorDeClientes {

    void cadastrarCliente(String nome, String email);

    String buscarClientePorEmail(String email);

}
