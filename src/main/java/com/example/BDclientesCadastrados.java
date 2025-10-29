package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class BDclientesCadastrados {
    ArrayList<cliente> ArmazenamentoDeClientes = new ArrayList<>();

    public void salvarCadastroNoSistema(cliente user) {
        ArmazenamentoDeClientes.add(user);
    }

    public void salvarClientesEmTXT() {
        try (BufferedWriter armazenamentoClientesnoTXT = new BufferedWriter(new FileWriter("clientes.txt"))) {
            for (cliente a : ArmazenamentoDeClientes) {
                armazenamentoClientesnoTXT.append(a.getNome() + "," + a.getEndereco() + "," + a.getCPF()
                        + "," + a.getEmail() + "," + a.getNascimento() + "," + a.getSenha() + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void puxarClientesPorTXT() {
        try (BufferedReader leitor = new BufferedReader(new FileReader("clientes.txt"))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length < 6) {
                    continue;
                }
                String nome = partes[0];
                String endereco = partes[1];
                long cpf = Long.parseLong(partes[2]);
                String email = partes[3];
                int nascimento = Integer.parseInt(partes[4]);
                String senha = partes[5];

                cliente adicionar = new cliente(nome, endereco, cpf, email, nascimento, senha);
                ArmazenamentoDeClientes.add(adicionar);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public cliente verificacaoparaLogin(String email, String senha) {
        for (cliente a : ArmazenamentoDeClientes) {
            if ((email.equals(a.getEmail())) && senha.equals(a.getSenha())) {
                return a;
            }
        }
        return null;
    }

}
