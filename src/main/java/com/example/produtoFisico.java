package com.example;

import java.time.LocalDate;

public class produtoFisico extends produtos {

    private final double dimensao;
    private final double peso;
    private final double estoque;

    public produtoFisico(String nome, String descricao, double precoBase, int dimensao, int peso, int estoque) {
        super(nome, descricao, precoBase);
        this.dimensao = dimensao;
        this.peso = peso;
        this.estoque = estoque;
    }

    public produtoFisico(int id, String nome, String descricao,
            double precoBase, double precoAtual, LocalDate dataCriacao, boolean Status, int dimensao, int peso,
            int estoque) {
        super(id, nome, descricao, precoBase, precoAtual, dataCriacao, Status);
        this.dimensao = dimensao;
        this.peso = peso;
        this.estoque = estoque;
    }

    @Override
    public double maisImposto() {
        return getPrecoBase() * 0.10;
    }

    public double getPrecoFinal() {
        return getPrecoBase() + maisImposto();
    }

    public double getEstoque() {
        return estoque;
    }

    public double getPeso() {
        return peso;
    }

    public double getDimensao() {
        return dimensao;
    }
}
