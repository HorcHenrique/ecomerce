package com.example;

import java.util.Scanner;

public class cliente { // pega email e senha pra realizar o login
    private final String nome;
    private final String endereco;
    private final long CPF;
    private final String email;
    private final int nascimento;
    private final String senha;

    carrinho Pessoal = new carrinho();

    public cliente(String nome, String endereco, long CPF, String email, int nascimento, String senha) {
        this.nome = nome;
        this.endereco = endereco;
        this.CPF = CPF;
        this.email = email;
        this.nascimento = nascimento;
        this.senha = senha;
    }

    public void comecarCompras(Scanner in, estoque Principal) {
    }

    public String getNome() {
        return this.nome;
    }

    public long getCPF() {
        return this.CPF;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public String getEmail() {
        return this.email;
    }

    public int getNascimento() {
        return this.nascimento;
    }

    public carrinho GetCarrinho() {
        return this.Pessoal;
    }

    public String getSenha() {
        return this.senha;
    }

}
