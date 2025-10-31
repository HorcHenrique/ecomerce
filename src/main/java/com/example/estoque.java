package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.InputMismatchException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class estoque {
    private final ArrayList<produtos> Estoque = new ArrayList<>(); // CRIANDO VETOR ESTOQUE

    public estoque() {
        Estoque.clear();
        BDestoque.puxarInfoEstoque(Estoque);
    }

    public void exportEstoque() {
        BDestoque.salvarInfoEmArquivo(Estoque);
    }
    

    public produtos AddEstoquePorEtapas(Scanner in) {
        double formato;
        while (true) {
            try {
                System.out.println("Digite o tipo do produto: ");
                System.out.println("1: Fisico");
                System.out.println("2: Digital");
                formato = in.nextInt();
                in.nextLine();
                if (formato == 1 || formato == 2) {
                    break;
                } else {
                    System.out.println("❌ Entrada invalida, digite 1 ou 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada invalida, digite 1 ou 2");
                in.nextLine();
            }
        }

        String nome;
        while (true) {
            try {
                System.out.println("Digite o nome do produto: ");
                nome = in.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada invalida, digite um texto");
                in.nextLine();
            }
        }

        String descricao;
        while (true) {
            try {
                System.out.println("Digite a descricao do produto: ");
                descricao = in.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada invalida, digite um texto");
                in.nextLine();
            }
        }

        double precoBase;
        while (true) {
            try {
                System.out.println("Digite o preco do produto: ");
                precoBase = in.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada invalida, digite um numero");
                in.nextLine();
            }
        }
        if (formato == 1) {
            int dimensao;
            while (true) {
                try {
                    System.out.println("Digite a dimensao do produto: ");
                    dimensao = in.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Entrada invalida, digite um numero");
                    in.nextLine();
                }
            }
            int peso;
            while (true) {
                try {
                    System.out.println("Digite o peso4 produto: ");
                    peso = in.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Entrada invalida, digite um numero");
                    in.nextLine();
                }
            }
            int estoque;
            while (true) {
                try {
                    System.out.println("Digite o estoque do produto: ");
                    estoque = in.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Entrada invalida, digite um numero");
                    in.nextLine();
                }
            }

            produtoFisico x = new produtoFisico(nome, descricao, precoBase, dimensao, peso, estoque);
            return x;
        } else {
            String URLproduto;
            while (true) {
                try {
                    System.out.println("Digite a URL para acessar o produto: ");
                    URLproduto = in.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Entrada invalida, digite um texto");
                    in.nextLine();
                }
            }
            URL UrlFinal;
            while (true) {
                try {
                    HttpsURLConnection conection = (HttpsURLConnection) new URL(URLproduto).openConnection();
                    conection.setRequestMethod("HEAD");
                    conection.setConnectTimeout(5000);
                    int responseCode = conection.getResponseCode();
                    conection.disconnect();
                    if (responseCode >= 200 && responseCode > 400) {
                        System.out.println("❌ Erro, Url nao pode nao exixtir");
                    } else {
                        System.out.println("✅ URL valida");
                        UrlFinal = new URL(URLproduto);
                        break;
                    }
                } catch (MalformedURLException e) {
                    System.out.println("❌ URL invalida, digite uma URL valida");
                    in.nextLine();
                } catch (java.io.IOException e) {
                    System.out.println("❌ Nao foi possivel conectar ao endereco informado");
                    in.nextLine();
                }
            }
            int tamanhoEmGB;
            while (true) {
                try {
                    System.out.println("Digite o tamanho do produto em GB: ");
                    tamanhoEmGB = in.nextInt();
                    in.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Entrada invalida, digite um numero");
                    in.nextLine();
                }
            }
            produtoDigital x = new produtoDigital(nome, descricao, precoBase, UrlFinal, tamanhoEmGB);
            return x;
        }
    }

    public void AddEstoque(produtos x) {
        Estoque.add(x); // ADICIONANDO AO ESTOQUE
        BDestoque.salvarInfoEmArquivo(Estoque);
    }

    public void removerProduto(int id) {
        boolean removed = Estoque.removeIf(p -> p.getID() == id);
        if (removed) {
            System.out.println("✅ Produto removido do estoque (ID: " + id + ")");
            BDestoque.salvarInfoEmArquivo(Estoque);
        } else {
            System.out.println("❌ Produto com ID " + id + " nao encontrado no estoque");
        }
    }

    public void alterarPreco(int id, Scanner in) {
        produtos a = Estoque.stream()
                .filter(p -> p.getID() == id)
                .findFirst()
                .orElse(null);
        if (a == null) {
            System.out.println("❌ Produto com ID " + id + " nao encontrado no estoque");
            return;
        }
        System.out.println("Valor atual: " + a.getPrecoAtual() + "R$");
        System.out.println("Digite o novo valor: ");
        boolean x = a.setPrecoBase(in.nextDouble());
        if (x) {
            System.out.println("Operacao bem sucedida! 😀");
            BDestoque.salvarInfoEmArquivo(Estoque);
        } else {
            System.out.println("ERRO, nao foi possivel atribuir o valor 🥸");
        }
    }

    public ArrayList<produtos> getEstoque() {
        return Estoque; // RETORNA ESTOQUE
    }

    public void Recomendados() {
    }

    public void PesquisaDeProdutos(Scanner in, carrinho carrinhoDoCliente) {
        System.out.println("Digite o nome do produto q vc quer 🔎");
        String pesquisa = in.nextLine(); // MOSTRA UMS SELECAO DE OPCOES PARA O ID DEPENDENDO DA ENTRADA

        System.out.println("Produtos relacionados!!");
        List<produtos> relacionados = Estoque.stream()
                .filter(a -> a.getNome() != null && a.getNome().contains(pesquisa))
                .collect(Collectors.toList());
        relacionados.forEach((a -> System.out.println(a.toString()))); // criacao da list recomendados e relacionados
        List<produtos> recomendados = Estoque.stream()
                .filter(a -> a.getDescricao() != null && a.getDescricao().contains(pesquisa))
                .filter(a -> a.getNome() == null || !a.getNome().contains(pesquisa))
                .collect(Collectors.toList());
        recomendados.forEach(a -> System.out.println(a.toString()));

        if (recomendados.isEmpty() && relacionados.isEmpty()) {
            System.out.println("❌ Nao foi encontrado nenhum produto ❌");
        } else {
            EscolherItem(relacionados, recomendados, in, carrinhoDoCliente); // PUXA O MTD Q PEGA IDS SE TIVER AGUM ITEM
                                                                             // RELACIONADO
        }
    }

    public void EscolherItem(List<produtos> relacionados, List<produtos> recomendados, Scanner in, carrinho x) {
        System.out.println("Digite o ID do produto q vc quer");
        final int idEscolhido;
        try {
            idEscolhido = in.nextInt(); // PUXA O ELEMENTO POR ID Q O USUARIO VAI DIGITAR
        } catch (java.util.InputMismatchException e) { // VERIFICA A QNTDE E ADICIONA AO CARRINHO
            System.out.println("Digite um numero! 🤨");
            return;
        }

        produtos escolhido = relacionados.stream()
                .filter(a -> a.getID() == idEscolhido)
                .findFirst().orElse(recomendados.stream()
                        .filter(a -> a.getID() == idEscolhido).findFirst().orElse(null));

        if (escolhido != null) {
            System.out.println("Produto escolhido: " + escolhido.toString());
            if (x.lista.containsKey(escolhido)) {
                x.lista.merge(escolhido, 1, Integer::sum); // Adiciona no Carrinho
            }
        } else {
            System.out.println("ERRO, voce digitou o id de forma errada");
        }
    }

}
