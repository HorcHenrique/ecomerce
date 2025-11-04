package com.example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;


public class carrinho {

    Map<produtos, Integer> lista = new LinkedHashMap<>();

    public Map<produtos, Integer> EXPORT() {
        return lista;
    }
    public void AddCarrinho(produtos produto, estoque Principal) {
        boolean exists = Principal.getEstoque().stream()
                .anyMatch(p -> p.getID() == produto.getID());

        if (exists) {
            lista.put(produto, lista.getOrDefault(produto, 0) + 1);
            System.out.println("✅ Produto adicionado no carrinho com sucesso");
        } else {
            System.out.println("❌ Ops!, esse produto nao esta na nossa loja 🥲");
        }
    }
    

    public Map.Entry<produtos, Integer> remover(String nome) {
        Optional<Map.Entry<produtos, Integer>> remocao = lista.entrySet()
                .stream().filter(n -> n.getKey().getNome().equalsIgnoreCase(nome))
                .findFirst();
        if (remocao.isPresent()) {
            Map.Entry<produtos, Integer> entry = remocao.get();
            lista.remove(entry.getKey());
            return entry;
        }
        return null;
    }

    public void MenuMeuCarrinho() {
        if(lista != null){
        System.out.println("🛒 Seu carrinho:");
        
        lista.forEach((produto, quantidade) -> {
            System.out.println(produto.toString());
            System.out.println("📦 Quantidade: " + quantidade);
            System.out.println("💵 Preco: " + quantidade * produto.getPrecoAtual());
        });
    }
    else{
        System.out.println("Voce nao tem produto nenhum no seu carrinho 😅");
    }

    }

    public double valorCarrinho() {
        if(lista != null){
        return lista.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrecoAtual() * e.getValue())
                .sum();
        }
        else{
            return 0;
        }
    }
}