package br.com.CarMatch.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadosMarca(@JsonProperty("codigo") Integer codigo,
                         @JsonProperty("nome") String nome) {
    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
