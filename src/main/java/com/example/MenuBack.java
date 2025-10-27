package com.example;

import java.util.Scanner;

public class MenuBack {
    Scanner in = new Scanner(System.in);
    GerenciadoDeCliente principalGC = new GerenciadoDeCliente();
    estoque principalE = new estoque();
    EntradaEcriacaoDeConta princpalEC = new EntradaEcriacaoDeConta();
    servicoDeVendas principalV = new servicoDeVendas();
    cliente user = princpalEC.menuLogin(in, principalGC);

    public void interfLogar() {
        menu(user);

    }

    public void menu(cliente user) {
        System.out.println("Bem vindo a loja");
        System.out.println("entrar como:");
        if (principalGC.verificacaoDeEntrada(user)) {
            System.out.println("0: ADM");
        }
        System.out.println("1: Cliente");
        System.out.println("2: Sair");
        int escolha = in.nextInt();

        if (escolha == 0 && principalGC.verificacaoDeEntrada(user)) {
            int opcao = 0;
            while (opcao != 5) {
                System.out.println("1: Adcionar Produtos");
                System.out.println("2: Remover Produtos");
                System.out.println("3: Alterar Valor de Produto");
                System.out.println("4: Consultar Produtos do estoque");
                System.out.println("5: Menu"); // Entrando como ADM
                opcao = in.nextInt();
                switch (opcao) {
                    case 1 -> principalE.AddEstoquePorEtapas(in);
                    case 2 -> {
                        System.out.println("Digite o id do produto 📝");
                        principalE.removerProduto(in.nextInt());
                    }
                    case 3 -> {
                        System.out.println("Digite o id do produto 📝");
                        principalE.removerProduto(in.nextInt());
                    }
                    case 4 -> principalE.getEstoque().stream().forEach(p -> System.out.println(p));
                    case 5 -> {
                        menu(user);
                    }
                    default -> throw new AssertionError();
                }
            }
        }

        if (escolha == 1) {
            int opcao = 0;
            while (opcao != 3) {
                System.out.println("Bem vindo a loja!");
                System.out.println("1: Comprar");
                System.out.println("2: Meu Carrinho");
                System.out.println("3: Sair");
                opcao = in.nextInt();

                switch (opcao) {
                    case 1 -> {
                        principalV.ComecoDeVenda(principalE, in, principalGC);
                    }
                    case 2 -> {
                        int op = 0;
                        while (op != 4) {
                            System.out.println("1: mostrar todos os produtos");
                            System.out.println("2: Remover produto");
                            System.out.println("3: Checkout");
                            System.out.println("4: voltar");
                        }
                        switch (op) {
                            case 1:
                                user.Pessoal.EXPORT();
                                break;
                            case 2:
                                System.out.println("Digite o nome do produto q vc quer remover 😟");
                                String nome = "";
                                while (true) {
                                    try {
                                            nome = in.nextLine();
                                            break;
                                    } catch (Exception e) {
                                        System.out.println("digite letras 😂");
                                    }
                                }
                                user.Pessoal.remover(nome);
                                break;
                            case 3:
                            Checkout principalCH = new Checkout();
                            principalCH.MenuCheckout(user, in, user.Pessoal);
                            default:
                                throw new AssertionError();
                        }

                    }
                    default -> throw new AssertionError();
                }
            }

        }

        if (escolha == 2) {
        } else {
            menu(user);
        }
    }

}
