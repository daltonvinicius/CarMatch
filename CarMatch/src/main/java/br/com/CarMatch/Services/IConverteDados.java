package br.com.CarMatch.Services;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);



}
