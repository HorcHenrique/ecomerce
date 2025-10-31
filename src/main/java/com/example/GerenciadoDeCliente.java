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
        puxarClientesPorTXT();
        boolean admJaExiste = Clientes.keySet().stream()
                .anyMatch(cliente -> cliente != null && cliente.getCPF() == 10493519030L);

        if (!admJaExiste) {
            cliente Henrique_Horch_ADM_PERMANENTE = new cliente("Henrique Carlesso Pereira Horch",
                    "Rua verissimo rosa 757, ap 704", 10493519030L, "hhorchenrique@gmail.com", 13032007, "Hcph2007");
            Clientes.put(Henrique_Horch_ADM_PERMANENTE, "ADM");
            System.out.println("✅ ADM permanente adicionado.");
            salvarClientesEmTXT();
        } else {
            System.out.println("✅ ADM permanente já existe no sistema.");
        }
    }

    public void addCliente(cliente a) {
        if (a != null) {
            Clientes.put(a, "cliente");
            salvarClientesEmTXT(); // ✅ Salva automaticamente após adicionar
            System.out.println("✅ Cliente adicionado e salvo: " + a.getNome());
        }
    }

    public void transformarEmAdmPorCpf(long cpf) {
        boolean encontrado = false;

        for (Map.Entry<cliente, String> objMap : Clientes.entrySet()) {
            cliente a = objMap.getKey();
            if (a != null && a.getCPF() == cpf) {
                Clientes.put(a, "ADM");
                System.out.println("✅ " + a.getNome() + " promovido a ADMIN!");
                encontrado = true;
                salvarClientesEmTXT(); // ✅ Salva após a alteração
                break;
            }
        }

        if (!encontrado) {
            System.out.println("❌ Cliente com CPF " + cpf + " não encontrado.");
        }
    }

    public boolean verificacaoDeEntrada(cliente a) {
        if (a != null) {
            String tipo = Clientes.keySet().stream()
                    .filter(p -> p != null && p.getCPF() == (a.getCPF()))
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
                if (a != null) { // ✅ Verificação de segurança
                    armazenamentoClientesnoTXT.append(a.getNome() + "," + a.getEndereco() + "," + a.getCPF()
                            + "," + a.getEmail() + "," + a.getNascimento() + "," + a.getSenha() + "," + entry.getValue()
                            + "\n");
                }
            }
            System.out.println("💾 Clientes salvos com sucesso!");
        } catch (Exception e) {
            System.out.println("❌ Não foi possível salvar as informações: " + e.getMessage());
        }
    }

    public void puxarClientesPorTXT() {
        try (BufferedReader leitor = new BufferedReader(new FileReader("clientes.txt"))) {
            String linha;
            int clientesCarregados = 0;

            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(",");

                if (partes.length < 7) {
                    continue;
                }

                try {
                    String nome = partes[0];
                    String endereco = partes[1];
                    long cpf = Long.parseLong(partes[2]);
                    String email = partes[3];
                    int nascimento = Integer.parseInt(partes[4]);
                    String senha = partes[5];
                    String tipo = partes[6];

                    boolean clienteJaExiste = Clientes.keySet().stream()
                            .anyMatch(c -> c != null && c.getCPF() == cpf);

                    if (!clienteJaExiste) {
                        cliente adicionar = new cliente(nome, endereco, cpf, email, nascimento, senha);
                        if ("ADM".equals(tipo)) {
                            Clientes.put(adicionar, "ADM");
                        } else {
                            Clientes.put(adicionar, "cliente");
                        }
                        clientesCarregados++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Erro ao converter número na linha: " + linha);
                }
            }

            System.out.println("📥 " + clientesCarregados + " clientes carregados do arquivo.");

        } catch (Exception e) {
            System.out.println("🔄 Iniciando programa do zero (arquivo não encontrado ou inválido)");
        }
    }

    // ✅ MÉTODO ADICIONAL: Para verificar se há duplicatas atuais
    public void verificarEDuplicatas() {
        System.out.println("\n🔍 VERIFICANDO DUPLICATAS...");

        Map<Long, Integer> contadorCPF = new LinkedHashMap<>();

        for (cliente c : Clientes.keySet()) {
            if (c != null) {
                long cpf = c.getCPF();
                contadorCPF.put(cpf, contadorCPF.getOrDefault(cpf, 0) + 1);
            }
        }

        boolean encontrouDuplicatas = false;
        for (Map.Entry<Long, Integer> entry : contadorCPF.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("❌ DUPLICATA: CPF " + entry.getKey() + " aparece " + entry.getValue() + " vezes");
                encontrouDuplicatas = true;
            }
        }

        if (!encontrouDuplicatas) {
            System.out.println("✅ Nenhuma duplicata encontrada!");
        }
    }

    // ✅ MÉTODO ADICIONAL: Para limpar duplicatas existentes
    public void limparDuplicatas() {
        System.out.println("\n🧹 LIMPANDO DUPLICATAS...");

        LinkedHashMap<cliente, String> clientesUnicos = new LinkedHashMap<>();
        int duplicatasRemovidas = 0;

        for (Map.Entry<cliente, String> entry : Clientes.entrySet()) {
            cliente c = entry.getKey();
            if (c != null) {
                // Se já existe um cliente com este CPF, mantém o primeiro encontrado
                boolean jaExiste = clientesUnicos.keySet().stream()
                        .anyMatch(cliente -> cliente != null && cliente.getCPF() == c.getCPF());

                if (!jaExiste) {
                    clientesUnicos.put(c, entry.getValue());
                } else {
                    duplicatasRemovidas++;
                    System.out.println("🗑️  Removendo duplicata: " + c.getNome() + " (CPF: " + c.getCPF() + ")");
                }
            }
        }

        // Substitui o Map original pelo Map limpo
        Clientes.clear();
        Clientes.putAll(clientesUnicos);

        System.out.println("✅ " + duplicatasRemovidas + " duplicatas removidas.");
        salvarClientesEmTXT(); // Salva o Map limpo
    }
    
}