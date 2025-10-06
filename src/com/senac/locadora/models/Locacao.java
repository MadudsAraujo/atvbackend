
package com.senac.locadora.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Locacao {
    private Date dataLocacao;
    private List<Filme> listaFilmes = new ArrayList<>();
    private double valorTotalApagar;

    public Locacao(Date dataLocacao) { this.dataLocacao = dataLocacao; }

    public void addFilme(Filme filme) {
        if (filme != null) {
            listaFilmes.add(filme);
            valorTotalApagar += filme.getValorLocacao();
        }
    }

    public double getValorTotalApagar() { return valorTotalApagar; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(dataLocacao.toString()).append(" ");
        for (Filme f : listaFilmes) sb.append(f.getTitulo()).append(", ");
        sb.append("Total: ").append(valorTotalApagar);
        return sb.toString();
    }
}
