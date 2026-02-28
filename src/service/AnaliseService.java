package service;

import model.Produto;
import java.util.List;

public class AnaliseService {

    public double calcularFaturamentoTotal(List<Produto> produtos) {
        double total = 0;
        for (Produto p : produtos) {
            total += p.calcularFaturamento();
        }
        return total;
    }

    public double calcularLucroTotal(List<Produto> produtos) {
        double total = 0;
        for (Produto p : produtos) {
            total += p.calcularLucro();
        }
        return total;
    }

    public Produto produtoMaisVendido(List<Produto> produtos) {
        Produto maisVendido = produtos.get(0);
        for (Produto p : produtos) {
            if (p.getQuantidadeVendida() > maisVendido.getQuantidadeVendida()) {
                maisVendido = p;
            }
        }
        return maisVendido;
    }
}