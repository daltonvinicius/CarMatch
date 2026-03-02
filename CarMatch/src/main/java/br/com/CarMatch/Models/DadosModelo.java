package br.com.CarMatch.Models;

public record DadosModelo(
        Integer codigo,
        String nome) {
    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
