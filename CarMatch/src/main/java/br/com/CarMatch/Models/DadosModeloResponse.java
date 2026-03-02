package br.com.CarMatch.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record DadosModeloResponse(
        @JsonProperty("modelos")List<DadosModelo> modelos,
        @JsonProperty("anos")List<DadosAno> anos) {
}
