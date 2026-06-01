package com.empresa.chamados.main;

import com.empresa.chamados.fila.SistemaDeChamado;
import com.empresa.chamados.model.Chamado;

public class Main {

    public static void main(String[] args) {

        SistemaDeChamado fila = new SistemaDeChamado();

        System.out.println("=== Adicionando chamados ===");
        fila.adicionar(new Chamado(3, "Atualizacao de software no setor financeiro"));
        fila.adicionar(new Chamado(1, "Servidor fora do ar - impacto critico na producao"));
        fila.adicionar(new Chamado(2, "Impressora do RH nao funciona"));
        fila.adicionar(new Chamado(1, "Banco de dados inacessivel - sistemas parados"));
        fila.adicionar(new Chamado(2, "Computador do diretor travando com frequencia"));
        fila.adicionar(new Chamado(3, "Solicitacao de novo mouse para colaborador"));
        fila.adicionar(new Chamado(1, "Falha na VPN bloqueando acesso remoto de todos"));

        System.out.println("Total na fila: " + fila.tamanho());

        System.out.println("\n=== Consultando proximo (sem remover) ===");
        System.out.println(fila.consultarOProximo());

        System.out.println("\n=== Atendendo chamados em ordem de prioridade ===");
        while (fila.tamanho() > 0) {
            System.out.println(fila.proximo());
        }

        System.out.println("\n=== Fila vazia: " + fila.tamanho() + " chamado(s) ===");
    }
}
