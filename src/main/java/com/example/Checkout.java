package com.example;
import java.util.Scanner;
import java.util.Map;
public class Checkout {
    
    public void MenuCheckout(cliente Usuario, Scanner in, Map<produtos, Integer> carrinho){
        System.out.println("CHECKOUT");
        System.out.println("Confira as informacoes");
        System.out.println("Nome:" + Usuario.getNome());
        System.out.println("CPF: "+ Usuario.getCPF());
        System.out.println("Endereco: " + Usuario.getEndereco());
        System.out.println("--------------------------------------");
        System.out.println("Produtos:");
        double total = 0.0;
        for(Map.Entry<produtos, Integer> a : carrinho.entrySet()){
            produtos p = a.getKey();
            int qty = a.getValue();
            double itemTotal = p.getPrecoAtual() * qty;
            System.out.println("nome: "+ p + " qntde: "+ qty + " valor: "+ itemTotal+"💰");
            total += itemTotal;
            System.out.println("--------------------------------------");
        }
        System.out.println("Valor Total: " + total);
        in.nextLine();
        in.nextLine();
    }
    }






