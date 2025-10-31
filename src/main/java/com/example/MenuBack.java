package com.example;

import java.util.Scanner;

public class MenuBack {
    Scanner in = new Scanner(System.in);
    GerenciadoDeCliente principalGC = new GerenciadoDeCliente();
    estoque principalE = new estoque();
    EntradaEcriacaoDeConta principalEC = new EntradaEcriacaoDeConta();
    servicoDeVendas principalV = new servicoDeVendas();

    public MenuBack() {
        principalE.inportEstoque(); // inporta o estoque da classe de filewriter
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
            while (opcao != 5) {
                clearTerminal.clear();
                System.out.println("1: Adcionar Produtos");
                System.out.println("2: Remover Produtos");
                System.out.println("3: Alterar Valor de Produto");
                System.out.println("4: Consultar Produtos do estoque");// adicionar metodo q transforma em adm
                System.out.println("5: Promover conta cliente para ADM");
                System.out.println("6: Menu"); // Entrando como ADM
                opcao = in.nextInt();
                switch (opcao) {
                    case 1:
                        principalE.AddEstoque(principalE.AddEstoquePorEtapas(in));
                        break;
                    case 2:
                        System.out.println("Digite o id do produto 📝");
                        principalE.removerProduto(in.nextInt());
                        break;
                    case 3:
                        System.out.println("Digite o id do produto 📝");
                        principalE.removerProduto(in.nextInt());
                        break;
                    case 4:
                        principalE.getEstoque().forEach(p -> System.out.println(p));
                        break;
                    case 5:
                        System.out.println("Digite o cpf do cliente");
                        long TAXA_DE_SEGURANCA_NRO_LONG = 100000000000L;
                        long cpf = in.nextLong() + TAXA_DE_SEGURANCA_NRO_LONG;
                        principalGC.transformarEmAdmPorCpf(cpf);
                    case 6:
                        BDestoque.salvarInfoEmArquivo(principalE.getEstoque());
                        menu();
                        break;
                    default:
                        System.out.println("Erro, digite um dos numeros mostrados");
                        break;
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
                        BDestoque.puxarInfoEstoque(principalE);
                        produtoFisico a = new produtoFisico("teste", null, opcao, opcao, escolha, opcao);
                        principalE.AddEstoque(a); //so para fazer o teste   
                        principalV.ComecoDeVenda(principalE, in, principalGC);
                    }
                    case 2 -> {
                        int op = 0;
                        while (op != 4) {
                            clearTerminal.clear();
                            System.out.println("1: mostrar todos os produtos");
                            System.out.println("2: Remover produto");
                            System.out.println("3: Checkout");
                            System.out.println("4: voltar");
                            op = in.nextInt();
                        }
                        switch (op) {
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

            BDestoque.salvarInfoEmArquivo(principalE.getEstoque()); //terminar o programa salvando
                        //estoque e cliente

        }
    }

}
