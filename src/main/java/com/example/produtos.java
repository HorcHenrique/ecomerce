package com.example;
import java.util.Random;
import java.time.LocalDate;
public abstract class produtos {
    private final int id;
    private final String nome;
    private final String descricao;
    private double precoBase;
    private double precoAtual;
    private final LocalDate dataCriacao;
    private final boolean Status;

    public produtos(String nome, String descricao, double precoBase) {
        Random rand = new Random();
        this.id = rand.nextInt(900_000_000) + 100_000_000;
        this.nome = nome;
        this.descricao = descricao;
        this.precoBase = precoBase;
        this.precoAtual = precoBase;
        this.dataCriacao = LocalDate.now();
        this.Status = true;
    }
    public produtos(int id, String nome, String descricao, 
    double precoBase, double precoAtual, LocalDate dataCriacao, boolean Status){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.precoBase = precoBase;
        this.precoAtual = precoAtual;
        this.dataCriacao = dataCriacao;
        this.Status = Status;
    }

    public void desconto25(){ precoAtual = precoAtual * 0.75; }
    public void desconto50(){ precoAtual = precoAtual * 0.50; }
    public abstract double maisImposto();
    
    //SETTER
    public boolean setPrecoBase(double precoBase) {
        if (precoBase > 0) {
            this.precoBase = precoBase;
            return true;
        } else {
            return false;
        }
    }


    //GETTERS
        public int getID(){return this.id;}
        public String getNome(){return this.nome;}
        public String getDescricao(){return this.descricao;}
        public double getPrecoAtual() { return precoAtual; }
        public double getPrecoBase() { return precoBase; }
        public LocalDate getCriacao(){return this.dataCriacao;}
        public boolean getStatus(){return this.Status;}
    
    @Override
    public String toString(){
        return  "✅" + getNome() +"("+getID()+")" + "\n" +
        "💵 Preco: "+ getPrecoAtual() +"\n" +
        "📝 Descricao:" + getDescricao();
    }
    

}
