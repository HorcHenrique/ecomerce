package com.example;

import java.util.Scanner;

public class MenuBack {
    Scanner in = new Scanner(System.in);
    GerenciadoDeCliente principalGC = new GerenciadoDeCliente();
    estoque principalE = new estoque();
    EntradaEcriacaoDeConta principalEC = new EntradaEcriacaoDeConta();
    servicoDeVendas principalV = new servicoDeVendas();

    public MenuBack() {

    }

    public void interfLogar() {
        menu();
    }

    cliente user = principalEC.menuLogin(in, principalGC);

    public void menu() {
        clearTerminal.clear();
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
            while (opcao != 6) {
                clearTerminal.clear();
                System.out.println("1: Adcionar Produtos");
                System.out.println("2: Remover Produtos");
                System.out.println("3: Alterar Valor de Produto");
                System.out.println("4: Consultar Produtos do estoque");// adicionar metodo q transforma em adm
                System.out.println("5: Promover conta cliente para ADM");
                System.out.println("6: Menu"); // Entrando como ADM
                opcao = in.nextInt();
                switch (opcao) {
                    case 1 -> principalE.AddEstoque(principalE.AddEstoquePorEtapas(in));
                    case 2 -> {
                        System.out.println("Digite o id do produto 📝");
                        principalE.removerProduto(in.nextInt());
                    }
                    case 3 -> {
                        System.out.println("Digite o id do produto 📝");
                        try {
                            int id = in.nextInt();
                            principalE.alterarPreco(id, in);
                        } catch (Exception a) {
                            System.out.println("Digite um numero! 🥸");
                            in.next(); // Limpa o buffer do scanner
                        }
                    }
                    case 4 -> {
                        System.out.println("teste");
                        principalE.mostraProdutos();
                    }
                    case 5 -> {
                        System.out.println("Digite o cpf do cliente");
                        long TAXA_DE_SEGURANCA_NRO_LONG = 100000000000L;
                        long cpf = in.nextLong() + TAXA_DE_SEGURANCA_NRO_LONG;
                        principalGC.transformarEmAdmPorCpf(cpf);
                    }
                    case 6 -> {
                        estoque.salvarInfoEmArquivo(principalE.getEstoque());
                        menu();
                    }
                    default -> {
                        System.out.println("Erro, digite um dos numeros mostrados");
                    }
                }
            }
        }

        if (escolha == 1) {
            clearTerminal.clear();
            int opcao = 0;
            while (opcao != 3) {
                System.out.println("Bem vindo a loja!");
                System.out.println("1: Comprar");
                System.out.println("2: Meu Carrinho");
                System.out.println("3: Sair");
                opcao = in.nextInt();

                switch (opcao) {
                    case 1 -> {
                        clearTerminal.clear();
                        principalV.ComecoDeVenda(principalE, in, principalGC);
                    }
                    case 2 -> {
                        int op2 = 0;
                        while (op2 != 4) {
                            clearTerminal.clear();
                            System.out.println("1: mostrar todos os produtos");
                            System.out.println("2: Remover produto");
                            System.out.println("3: Checkout");
                            System.out.println("4: voltar");
                            op2 = in.nextInt();
                            switch (op2) {
                                case 1:
                                    clearTerminal.clear();
                                    user.Pessoal.MenuMeuCarrinho();
                                    break;
                                case 2:
                                    
                                    clearTerminal.clear();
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
                                    clearTerminal.clear();
                                    Checkout principalCH = new Checkout();
                                    principalCH.MenuCheckout(user, in, user.Pessoal);
                                case 4:
                                    clearTerminal.clear();
                                    menu();
                                default:
                                    throw new AssertionError();
                            }
                        }
                    }

                    case 3 -> {
                        menu();
                    }
                    default -> throw new AssertionError();
                }
            }
        }

        if (escolha == 2) {
            clearTerminal.clear();
            user = principalEC.menuLogin(in, principalGC);
            estoque.salvarInfoEmArquivo(principalE.getEstoque()); // terminar // salvando
            // estoque e cliente

        }
    }
}
