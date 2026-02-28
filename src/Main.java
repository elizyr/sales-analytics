import model.Produto;
import service.AnaliseService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500, 2500, 10));
        produtos.add(new Produto("Mouse", 80, 30, 50));
        produtos.add(new Produto("Teclado", 150, 70, 30));

        AnaliseService analise = new AnaliseService();

        System.out.println("Faturamento Total: " + analise.calcularFaturamentoTotal(produtos));
        System.out.println("Lucro Total: " + analise.calcularLucroTotal(produtos));

        Produto maisVendido = analise.produtoMaisVendido(produtos);
        System.out.println("Produto mais vendido: " + maisVendido.getNome());
    }
}