package com.example;

import java.util.Scanner;

public class servicoDeVendas {


    public void ComecoDeVenda(estoque Estoque, Scanner in, GerenciadoDeCliente a) {
        boolean resposta = false;
        while (!resposta) {
            System.out.println("Digite o nome do produto q quer comprar");
            String produto = in.nextLine();
            java.util.Optional<?> match = Estoque.getEstoque().stream()
                    .filter(p -> p.toString().equalsIgnoreCase(produto))
                    .findFirst();
            if (match.isPresent()) {
                resposta = true;
                System.out.println("Produto encontrado: " + match.get());
                System.out.println("Adicionando ao carrinho");
            } else {
                System.out.println("Produto não encontrado");
            }
        }
    }
}