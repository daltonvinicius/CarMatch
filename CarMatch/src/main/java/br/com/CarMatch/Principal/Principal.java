package br.com.CarMatch.Principal;

import br.com.CarMatch.Models.*;
import br.com.CarMatch.Services.ConsumoApi;
import br.com.CarMatch.Services.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public void executarPrincipal(){
        Scanner sc = new Scanner(System.in);
        ConsumoApi consumoApi = new ConsumoApi();
        ConverteDados conversor = new ConverteDados();

            System.out.printf("""
                    Carros
                    Motos
                    Caminhões
                    
                    Diga qual opção desejada para a busca.
                    
                    """);
            var respostaTipo = sc.nextLine();

            var json = consumoApi
                    .obterDados("https://parallelum.com.br/fipe/api/v1/" + respostaTipo.toLowerCase() + "/marcas");

            List<DadosMarca> lista = conversor.obterLista(json, DadosMarca.class);

            List<DadosMarca> listaOrdenada = lista.stream()
                    .sorted(Comparator.comparing(DadosMarca::codigo))
                    .toList();

            System.out.println("PEGANDO A API E TRANSFORMANDO EM UMA LISTA E CONVERTENDO O INDEXADOR PARA FICAR ORDENADO");
            System.out.println(listaOrdenada);


            System.out.println("ESCOLHA A MARCA PARA PESQUISA através do indice");
            for (int i = 0; i < listaOrdenada.size(); i++) {
                System.out.println(listaOrdenada.get(i));
            }
            var respostaMarca = sc.nextLine();

        json = consumoApi
                .obterDados("https://parallelum.com.br/fipe/api/v1/" + respostaTipo.toLowerCase() + "/marcas/" + respostaMarca + "/modelos");

        DadosModeloResponse modeloResponse = conversor.obterDados(json, DadosModeloResponse.class);

        List<DadosModelo> modelos = modeloResponse.modelos().stream()
                .sorted(Comparator.comparing(DadosModelo::nome))
                .toList();


        System.out.println("Escolha o modelo desejado: ");
        for (int i = 0; i < modelos.size(); i++) {
            System.out.println(modelos.get(i));
        }

        var respostaModelo = sc.nextLine();

        json = consumoApi
                .obterDados("https://parallelum.com.br/fipe/api/v1/" + respostaTipo.toLowerCase() + "/marcas/" + respostaMarca + "/modelos/" + respostaModelo + "/anos");

        List<DadosAno> anos = conversor.obterLista(json,DadosAno.class);

        List<DadosVeiculo> dadosVeiculosList = new ArrayList<>();
        for (int i = 0; i < anos.size(); i++) {
            json = consumoApi
                    .obterDados("https://parallelum.com.br/fipe/api/v1/" + respostaTipo.toLowerCase() + "/marcas/" + respostaMarca + "/modelos/" + respostaModelo + "/anos/" + anos.get(i).codigo());
            dadosVeiculosList.add(conversor.obterDados(json,DadosVeiculo.class));

        }

        for (int i = 0; i < dadosVeiculosList.size(); i++) {
            System.out.println(dadosVeiculosList.get(i));
        }

    }
    }


