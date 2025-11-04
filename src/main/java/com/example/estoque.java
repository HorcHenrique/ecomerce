package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.InputMismatchException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import javax.net.ssl.HttpsURLConnection;
















public class estoque {
    public ArrayList<produtos> Estoque; // CRIANDO VETOR ESTOQUE

    public estoque() {
        Estoque = new ArrayList<>();
        puxarInfoEstoque();
    }

    public ArrayList<produtos> getEstoque() {
        return Estoque;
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
        salvarInfoEmArquivo(Estoque);
    }

    public void removerProduto(int id) {
        boolean removed = Estoque.removeIf(p -> p.getID() == id);
        if (removed) {
            System.out.println("✅ Produto removido do estoque (ID: " + id + ")");
            salvarInfoEmArquivo(Estoque);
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
            salvarInfoEmArquivo(Estoque);
        } else {
            System.out.println("ERRO, nao foi possivel atribuir o valor 🥸");
        }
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

    public static void salvarInfoEmArquivo(List<produtos> principal) {

        if (principal == null)
            return;
        try (BufferedWriter BDestoque = new BufferedWriter(new FileWriter("estoque.txt"))) {
            for (produtos a : principal) {
                String virgula = ",";
                BDestoque.append(a.getID() + virgula + a.getNome() +
                        virgula + a.getDescricao() + virgula + a.getPrecoBase()
                        + virgula + a.getPrecoAtual() + virgula + a.getCriacao() + virgula +
                        a.getStatus());
                // ate aq tudo tem 7 partes
                if (a instanceof produtoFisico) {
                    produtoFisico pf = (produtoFisico) a;
                    BDestoque.append(virgula + "fisico" + virgula + pf.getDimensao() + virgula
                            + pf.getPeso() + virgula + pf.getEstoque() + "\n");
                    // aq 10 mais identificacao de produto fisico
                } else if (a instanceof produtoDigital) {
                    produtoDigital pd = (produtoDigital) a;
                    BDestoque.append(virgula + "digital" + virgula + pd.getUrlDownload()
                            + virgula + pd.getTamanho() + "\n");
                    // aq 9 mais identificacao de produto digital
                }
            }
        } catch (Exception e) {
        }
    }

    private void puxarInfoEstoque() {
        File arquivo = new File("estoque.txt");
        System.out.println("Iniciando carregamento do estoque. Arquivo existe? " + arquivo.exists());
        if (!arquivo.exists()) {
            System.out.println("Arquivo estoque.txt não encontrado. Iniciando com estoque vazio.");
            return;
        }

        try (BufferedReader a = new BufferedReader(new FileReader("estoque.txt"))) {
            String linha;
            int count = 0;
            while ((linha = a.readLine()) != null) {
                count++;
                System.out.println("Lendo linha " + count + ": " + linha);
                String[] partes = linha.split(",");
                System.out.println("Número de partes: " + partes.length);
                if (partes.length < 7) {
                    System.out.println("Linha ignorada (menos de 7 partes): " + linha);
                    continue;
                }
                try {
                    int id = Integer.parseInt(partes[0]);
                    String nome = partes[1];
                    String descricao = partes[2];
                    double precoBase = Double.parseDouble(partes[3]);
                    double precoAtual = Double.parseDouble(partes[4]);
                    LocalDate criacao = LocalDate.parse(partes[5]);
                    boolean status = Boolean.parseBoolean(partes[6]);
                    System.out.println("Dados básicos lidos: ID=" + id + ", Nome=" + nome + ", Preço Base=" + precoBase
                            + ", Preço Atual=" + precoAtual + ", Criação=" + criacao + ", Status=" + status);

                    if (partes.length > 7 && "fisico".equals(partes[7])) {

                        int dimensao = partes.length > 8 ? (int) Double.parseDouble(partes[8]) : 0;
                        int peso = partes.length > 9 ? (int) Double.parseDouble(partes[9]) : 0;
                        int estoque = partes.length > 10 ? (int) Double.parseDouble(partes[10]) : 0;

                        System.out.println("Criando produto físico com dimensao=" + dimensao + ", peso=" + peso
                                + ", estoque=" + estoque);
                        produtoFisico x = new produtoFisico(id, nome, descricao,
                                precoBase, precoAtual, criacao, status, dimensao, peso,
                                estoque);
                        Estoque.add(x);
                        System.out.println("Produto físico adicionado. Tamanho do estoque: " + Estoque.size());
                    } else if (partes.length > 7 && "digital".equals(partes[7])) {
                        URL urlDownload = partes.length > 8 ? new URL(partes[8]) : null;
                        int tamanho = partes.length > 9 ? Integer.parseInt(partes[9]) : 0;
                        System.out.println("Criando produto digital com url=" + urlDownload + ", tamanho=" + tamanho);
                        produtoDigital x = new produtoDigital(id, nome, descricao, precoBase, precoAtual, criacao,
                                status,
                                urlDownload, tamanho);
                        Estoque.add(x);
                        System.out.println("Produto digital adicionado. Tamanho do estoque: " + Estoque.size());
                    } else {
                        System.out.println("Tipo de produto não reconhecido. Parte[7] = "
                                + (partes.length > 7 ? partes[7] : "Não existe"));
                    }
                } catch (Exception e) {
                    System.out.println("Erro ao processar linha: " + linha);
                    e.printStackTrace();
                }
            }
            System.out.println("Total de linhas lidas: " + count);
            System.out.println("Total de produtos no estoque: " + Estoque.size());
        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo estoque.txt");
            e.printStackTrace();
        }
    }

    public void mostraProdutos() {
        for (produtos p : Estoque) {
            System.out.println("--------------------------------------------------------------------" + "\n" +
                    "nome:         ID:                       Preco base:    " + "\n" +
                    p.getNome() + ",                  " + p.getID() + ",                  " + p.getPrecoBase() + "\n" +
                    "------------------------------------------------------------------------------");
        }

    }
}
