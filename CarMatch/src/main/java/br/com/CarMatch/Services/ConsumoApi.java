package br.com.CarMatch.Services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class ConsumoApi {
   public String obterDados(String endereco){
        // 1. Endereço da API
        String url = endereco;

        // 2. Criar Cliente HTTP
        HttpClient client = HttpClient.newHttpClient();

        // 3. Criar a Requisição
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // 4. Enviar a requisição e obter resposta
       HttpResponse<String> response = null;
       try {
           response = client.send(request, HttpResponse.BodyHandlers.ofString());
       } catch (IOException e) {
           throw new RuntimeException(e);
       } catch (InterruptedException e) {
           throw new RuntimeException(e);
       }

       String json = response.body();

        return json;
    }
}

