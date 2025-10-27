package com.example;
import java.net.URL;
public class produtoDigital extends produtos {
    private final URL urlDownload;
    private final double tamanho;

    public produtoDigital(String nome, String descricao, double precoBase, URL urlDownload, int tamanho){
        super(nome, descricao, precoBase);
        this.urlDownload = urlDownload;
        this.tamanho = tamanho;
    }

    @Override
    public double maisImposto(){
        return 0;
    }
    public double getPrecoFinal() {
        return getPrecoBase() + maisImposto();
    }

    public double getTamanho() {
        return tamanho;
    }

    public URL getUrlDownload() {
        return urlDownload;
    }
    
}
