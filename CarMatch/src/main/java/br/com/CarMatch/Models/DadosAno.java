package br.com.CarMatch.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadosAno(@JsonProperty("codigo") String codigo,
                       @JsonProperty("nome") String nome) {
}
