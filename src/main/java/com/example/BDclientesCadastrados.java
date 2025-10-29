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
    public void puxarClientesPorTXT(){
        try (BufferedReader leitor = new BufferedReader(new FileReader("clientes.txt"))){
        String linha;
        while((linha = leitor.readLine()) != null){
            String[] partes = linha.split(",");
            
        }
        } catch (Exception e) {
        }
    }

}
