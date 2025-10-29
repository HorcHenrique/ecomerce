package com.example;

public class Excecoes extends Exception {

    public static void nomeInvalido(String nome) throws Exception {
        if (!nome.contains(" ")) {
            throw new Exception("Nome inválido, nome completo.");
        }
    }

    public static void cpfInvalido(long cpf) throws Exception {
        if (cpf < 100000000000L || cpf > 999999999999L) {
            throw new Exception("cpf invalido 📝");
        }
    }
    public static void emailInvalido(String email) throws Exception{
        if(!email.contains("@")){
            throw  new Exception("Email invalido");
        }
    }
    public static void senhaInvalida(String senha) throws Exception {
        if (senha == null) {
            throw new Exception("Senha inválida: não pode ser nula.");
        }
        if (!senha.chars().anyMatch(Character::isUpperCase)) {
            throw new Exception("Senha inválida: deve conter ao menos uma letra maiúscula.");
        }
        if (senha.length() < 8) {
            throw new Exception("Senha inválida: deve conter ao menos 8 caracteres.");
        }
        if (!senha.chars().anyMatch(Character::isDigit)) {
            throw new Exception("Senha inválida: deve conter ao menos um dígito.");
        }
    }
}