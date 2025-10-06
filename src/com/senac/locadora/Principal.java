
package com.senac.locadora;

import com.senac.locadora.models.*;
import java.util.Random;

public class Principal {
    public static void main(String[] args) {
        Filme[] filmes = {
            new Filme("Salt", 3.5),
            new Filme("Heroes", 4.0),
            new Filme("X-Men", 5.0),
            new Filme("Inception", 6.0),
            new Filme("Toy Story", 2.5),
            new Filme("Matrix", 4.5),
            new Filme("Parasite", 5.5),
            new Filme("Interstellar", 7.0),
            new Filme("La La Land", 4.0),
            new Filme("The Godfather", 8.0)
        };

        Conta[] contas = {
            new Conta(new Cliente("Danilo Farias")),
            new Conta(new Cliente("Maria Eduarda")),
            new Conta(new Cliente("Ana Pereira"))
        };

        Random r = new Random();
        for (Conta c : contas) {
            for (int i = 0; i < 5; i++) {
                int qnt = 1 + r.nextInt(5);
                Filme[] loc = new Filme[qnt];
                for (int j = 0; j < qnt; j++) loc[j] = filmes[r.nextInt(filmes.length)];
                c.locarFilmes(loc);
            }
            System.out.println(c.extratoHistorico());
            System.out.println("Saldo: " + c.getSaldoDevedor());
            System.out.println("------------------------------");
        }
    }
}
