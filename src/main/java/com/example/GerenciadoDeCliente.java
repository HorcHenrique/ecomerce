package com.example;

import java.util.LinkedHashMap;

public class GerenciadoDeCliente {
    LinkedHashMap<cliente, String> Clientes = new LinkedHashMap<>();

    public void addCliente(cliente a) {
        Clientes.put(a,"cliente" );
    }
    public void transformarADM(cliente a){
        Clientes.put(a,"ADM");
    }
    public boolean verificacaoDeEntrada(cliente a) {
        String tipo = Clientes.keySet().stream()
                .filter(p -> p.getCPF()==(a.getCPF()))
                .findFirst()
                .map(client -> Clientes.get(client))
                .orElse(null);
                
        return "ADM".equals(tipo);
    }
}

