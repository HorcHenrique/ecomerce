package com.example;

import java.util.Scanner;

public class EntradaEcriacaoDeConta {

    public cliente menuLogin(Scanner in, GerenciadoDeCliente a) {
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("Antes de comecar suas compras faca login ou crie uma conta nova");
            System.out.println("1: sign-in");
            System.out.println("2: Log-in");
            System.out.println("3: Sair");

            try {
                String line = in.nextLine();
                opcao = Integer.parseInt(line.trim());
            } catch (NumberFormatException | java.util.NoSuchElementException | IllegalStateException e) {
                System.out.println("Opcao invalida, tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1 -> {
                    signIn(in, a);
                }
                case 2 -> {
                    cliente c = logIn(in, a);
                    if (c != null)
                        return c;
                }
                case 3 -> {
                    
                }
                default -> System.out.println("Opcao invalida, tente novamente.");
            }
        }
        return null;
    }

    public cliente logIn(Scanner in, GerenciadoDeCliente a) {

        while (true) {
            System.out.println("Digite seu e-mail");
            String email = in.nextLine();
            System.out.println("Digite a senha");
            String senha = in.nextLine();

            cliente resposta = a.Clientes.keySet().stream()
                    .filter(n -> n.getEmail().equals(email))
                    .filter(n -> n.getSenha().equals(senha))
                    .findFirst()
                    .orElse(null);

            if (resposta != null) {
                return resposta;
            } else {
                System.out.println("ERRO, nao foi encontrada um usuario com essas informacoes ❌");
            }
        }
    }

    public void signIn(Scanner in, GerenciadoDeCliente a) {
        String nome = "";
        String endereco = "";
        long cpf = 0;
        String email = "";
        int nascimento = 0;
        String senha = "";

        System.out.println("📝 Digite seu nome completo: ");
        boolean manter = true;
        while (manter) {
            try {
                nome = in.nextLine();
                Excecoes.nomeInvalido(nome);
                manter = false;
            } catch (Exception e) {
                System.out.println("Entrada inválida, Digite seu nome e sobrenome 🤪");
                in.nextLine();
            }
        }

        System.out.println("📝 Digite seu endereco");
        manter = true;
        while (manter) {

            try {
                endereco = in.nextLine();
                manter = false;
            } catch (Exception e) {
                System.out.println("Entrada Invalida, digite palavras 😛");
            }
        }
        System.out.println("📝 Digite seu cpf");
        manter = true;
        while (manter) {
            try {
                cpf = in.nextLong();
                Excecoes.cpfInvalido(cpf);
                manter = false;
            } catch (Exception e) {
                System.out.println("Entrada inválida, digite um cpf valido com apenas numeros 🙂");
                in.nextLine();
            }
        }
        System.out.println("📝 Digite seu email");
        manter = true;
        while (manter) {
            try {
                email = in.nextLine();
                Excecoes.emailInvalido(email);
                manter = false;
            } catch (Exception e) {
                System.out.println("Entrada inválida, digite seu email com @ 😟");
                in.nextLine();
            }
        }

        System.out.println("Digite sua data de nascimento, digite tudo junto 🤨");
        manter = true;
        while (manter) {
            try {
                nascimento = in.nextInt();
                manter = false;
            } catch (Exception e) {
                System.out.println("Entrada inválida. Digite apenas numeros ☠️");
                in.nextLine();
            }
        }
        try {
            System.out.println("📝 Digite sua senha:");
            System.out.println("No minimo 1 letra maisucula 🦾");
            System.out.println("No minimo 8 caracteres 😋");
            System.out.println("No minimo um numero №");
            senha = in.nextLine();
            Excecoes.senhaInvalida(senha);
        } catch (Exception e) {
            System.out.println("Erro, alguma informacao nao bate");
        }

        cliente x = new cliente(nome, endereco, cpf, email, nascimento, senha);
        try {
            a.addCliente(x);
            System.out.println("Cliente cadastrado com sucesso ✅");
        } catch (Exception e) {
            System.out.println("Erro, o cliente nao pose");
        }
        a.addCliente(x);

    }

}
