package br.com.CarMatch.Models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadosVeiculo(@JsonProperty("Valor") String valor,
                           @JsonProperty("Marca") String marca,
                           @JsonProperty("Modelo") String modelo,
                           @JsonProperty("AnoModelo") String anoModelo) {

    @Override
    public String toString() {
        return "Valor: " + valor + " - " + " Ano: " + anoModelo + " - " + "Modelo: " + modelo;
    }
}
