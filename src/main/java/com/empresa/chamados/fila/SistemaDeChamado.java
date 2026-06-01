package com.empresa.chamados.fila;

import com.empresa.chamados.model.Chamado;

public class SistemaDeChamado {

    private static class No {
        Chamado chamado;
        No proximo;

        No(Chamado chamado) {
            this.chamado = chamado;
            this.proximo = null;
        }
    }

    private No cabeca;
    private long tamanho;

    public SistemaDeChamado() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionar(Chamado chamado) {
        No novoNo = new No(chamado);

        if (cabeca == null || devePreceder(chamado, cabeca.chamado)) {
            novoNo.proximo = cabeca;
            cabeca = novoNo;
        } else {
            No atual = cabeca;
            while (atual.proximo != null && !devePreceder(chamado, atual.proximo.chamado)) {
                atual = atual.proximo;
            }
            novoNo.proximo = atual.proximo;
            atual.proximo = novoNo;
        }

        tamanho++;
    }

    public Chamado proximo() {
        if (cabeca == null) return null;
        Chamado chamado = cabeca.chamado;
        cabeca = cabeca.proximo;
        tamanho--;
        return chamado;
    }

    public Chamado consultarOProximo() {
        if (cabeca == null) return null;
        return cabeca.chamado;
    }

    public long tamanho() {
        return tamanho;
    }

    private boolean devePreceder(Chamado a, Chamado b) {
        if (a.getPrioridade() != b.getPrioridade()) {
            return a.getPrioridade() < b.getPrioridade();
        }
        return a.getOrdemCriacao() < b.getOrdemCriacao();
    }
}
