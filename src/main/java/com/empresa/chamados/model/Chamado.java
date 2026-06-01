package com.empresa.chamados.model;

public class Chamado {

    private int prioridade;
    private String descricao;
    private long ordemCriacao;

    private static long contador = 0;

    public Chamado(int prioridade, String descricao) {
        this.prioridade = prioridade;
        this.descricao = descricao;
        this.ordemCriacao = ++contador;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public long getOrdemCriacao() {
        return ordemCriacao;
    }

    @Override
    public String toString() {
        return "Chamado{prioridade=" + prioridade + ", descricao='" + descricao + "', ordemCriacao=" + ordemCriacao + "}";
    }
}
