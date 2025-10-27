package com.example;
import java.util.Scanner;
public class Checkout {
    
    
    public void MenuCheckout(cliente Usuario, Scanner in, carrinho carrinho){
        System.out.println("CHECKOUT");
        System.out.println("Confira as informacoes");
        System.out.println("Nome:" + Usuario.getNome());
        System.out.println("CPF: "+ Usuario.getCPF());
        System.out.println("Endereco: " + Usuario.getEndereco());
        System.out.println("Valor Total: " + carrinho.valorCarrinho());

    }





}
