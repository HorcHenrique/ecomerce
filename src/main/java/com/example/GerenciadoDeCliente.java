package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.LinkedHashMap;
import java.util.Map;
public class GerenciadoDeCliente {
    LinkedHashMap<cliente, String> Clientes = new LinkedHashMap<>();

    public GerenciadoDeCliente() {
        cliente Henrique_Horch_ADM_PERMANENTE = new cliente("Henrique Carlesso Pereira Horch",
                "Rua verissimo rosa 757, ap 704", 10493519030L, "hhorchenrique@gmail.com", 13032007, "Hcph2007");
                Clientes.put(Henrique_Horch_ADM_PERMANENTE, "ADM");
    }

    public void addCliente(cliente a) {
        Clientes.put(a, "cliente");
    }

    public void transformarEmAdmPorCpf(long cpf) {

        for (Map.Entry<cliente, String> objMap : Clientes.entrySet()) {
            cliente a = objMap.getKey();
            if (a.getCPF() == cpf) {
                Clientes.put(a, "ADM");
            }
        }
    }

    public boolean verificacaoDeEntrada(cliente a) {
        if(a != null){
        String tipo = Clientes.keySet().stream()
                .filter(p -> p.getCPF() == (a.getCPF()))
                .findFirst()
                .map(client -> Clientes.get(client))
                .orElse(null);

        return "ADM".equals(tipo);
        }
        return false;
    }

    public void salvarClientesEmTXT() {
        try (BufferedWriter armazenamentoClientesnoTXT = new BufferedWriter(new FileWriter("clientes.txt"))) {
            for (Map.Entry<cliente, String> entry : Clientes.entrySet()) {
                cliente a = entry.getKey();
                armazenamentoClientesnoTXT.append(a.getNome() + "," + a.getEndereco() + "," + a.getCPF()
                        + "," + a.getEmail() + "," + a.getNascimento() + "," + a.getSenha() + "," + entry.getValue()
                        + "\n");
            }
        } catch (Exception e) {
            System.out.println("n, foi possivel salvar as informacoes");
        }
    }

    public void puxarClientesPorTXT() {
        try (BufferedReader leitor = new BufferedReader(new FileReader("clientes.txt"))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(",");

                if (partes.length < 7) {
                    continue;
                }
                String nome = partes[0];
                String endereco = partes[1];
                long cpf = Long.parseLong(partes[2]);
                String email = partes[3];
                int nascimento = Integer.parseInt(partes[4]);
                String senha = partes[5];
                String tipo = partes[6];
                cliente adicionar = new cliente(nome, endereco, cpf, email, nascimento, senha);
                if ("ADM".equals(tipo)) {
                    Clientes.put(adicionar, "ADM");
                } else {
                    Clientes.put(adicionar, "cliente");
                }
            }
        } catch (Exception e) {
            System.out.println("iniciano programa do zero");
        }
    }

}
