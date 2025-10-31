package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.List;
import java.net.URL;

public class BDestoque {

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

    public static void puxarInfoEstoque(List<produtos> principal) {
        try (BufferedReader a = new BufferedReader(new FileReader("estoque.txt"))) {
            String linha;
            while ((linha = a.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length < 7) {
                    continue;
                }
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                String descricao = partes[2];
                double precoBase = Double.parseDouble(partes[3]);
                double precoAtual = Double.parseDouble(partes[4]);
                LocalDate criacao = LocalDate.parse(partes[5]);
                boolean status = Boolean.parseBoolean(partes[6]);
                if (partes.length > 7 && "fisico".equals(partes[7])) {
                    int dimensao = partes.length > 8 ? Integer.parseInt(partes[8]) : 0;
                    int peso = partes.length > 9 ? Integer.parseInt(partes[9]) : 0;
                    int estoque = partes.length > 10 ? Integer.parseInt(partes[10]) : 0;
                    produtoFisico x = new produtoFisico(id, nome, descricao,
                            precoBase, precoAtual, criacao, status, dimensao, peso,
                            estoque);
                    principal.add(x);
                } else {
                    URL urlDownload = partes.length > 8 ? new URL(partes[8]) : null;
                    int tamanho = partes.length > 9 ? Integer.parseInt(partes[9]) : 0;
                    System.out.println("Produto digital lido: id=" + id + ", nome=" + nome + ", url=" + urlDownload);
                    produtoDigital x = new produtoDigital(id, nome, descricao, precoBase, precoAtual, criacao, status, urlDownload, tamanho);
                    principal.add(x);
                }
            }
        } catch (Exception e) {}
    }

}
