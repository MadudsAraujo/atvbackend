
package com.senac.locadora.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Conta {
    private Cliente cliente;
    private double saldoDevedor;
    private List<Locacao> historicoLocacao = new ArrayList<>();

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.saldoDevedor = 0.0;
    }

    public void locarFilmes(Filme[] filmes) {
        Locacao loc = new Locacao(new Date());
        for (Filme f : filmes) loc.addFilme(f);
        historicoLocacao.add(loc);
        saldoDevedor += loc.getValorTotalApagar();
    }

    public void pagarDebito(double valor) {
        saldoDevedor -= valor;
        if (saldoDevedor < 0) saldoDevedor = 0;
    }

    public String extratoHistorico() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nHistórico de ").append(cliente.getNome()).append("\n");
        for (Locacao l : historicoLocacao)
            sb.append(l.toString()).append("\n");
        return sb.toString();
    }

    public double getSaldoDevedor() { return saldoDevedor; }
    public Cliente getCliente() { return cliente; }
}
