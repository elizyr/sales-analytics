package model;

public class Produto {

    private String nome;
    private double preco;
    private double custo;
    private int quantidadeVendida;

    public Produto(String nome, double preco, double custo, int quantidadeVendida) {
        this.nome = nome;
        this.preco = preco;
        this.custo = custo;
        this.quantidadeVendida = quantidadeVendida;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getCusto() {
        return custo;
    }

    public int getQuantidadeVendida() {
        return quantidadeVendida;
    }

    public double calcularFaturamento() {
        return preco * quantidadeVendida;
    }

    public double calcularLucro() {
        return (preco - custo) * quantidadeVendida;
    }
}