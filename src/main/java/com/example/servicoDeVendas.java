package com.example;

import java.util.Scanner;

public class servicoDeVendas {


    public void ComecoDeVenda(estoque Estoque, Scanner in, GerenciadoDeCliente a) {
        boolean resposta = false;
        System.out.println("Digite o nome do produto q quer comprar, ou digite sair para voltar ao menu");
        in.nextLine(); //resolver bug de quebra de linha 
        while (!resposta) {
            String produto = in.nextLine();
            if (produto.equalsIgnoreCase("sair")) {
                break;
            }
            java.util.Optional<?> match = Estoque.getEstoque().stream()
                    .filter(p -> p.getNome().equalsIgnoreCase(produto))
                    .findFirst();
            if (match.isPresent()) {
                resposta = true;
                System.out.println("Produto encontrado: " + match.get());
                //adicionar ao carrinho do cliente 
                System.out.println("Adicionando ao carrinho");
                System.out.println("Aperte enter para continuar");
                in.nextLine();
                clearTerminal.clear();
            } else {
                System.out.println("Produto não encontrado");
            }
        }
    }
}