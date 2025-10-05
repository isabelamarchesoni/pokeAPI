package br.edu.fatecpg.tp.MinhaApi;

import br.edu.fatecpg.tp.MinhaApi.client.ConsomeApi;
import br.edu.fatecpg.tp.MinhaApi.model.DadosPokemon;
import br.edu.fatecpg.tp.MinhaApi.service.ConverteDados;
public class Main {
    public static void main(String[] args) {
        String endereco = "https://pokeapi.co/api/v2/pokemon/pikachu";

        ConsomeApi api = new ConsomeApi();
        String json = api.obterDados(endereco);

        if (json != null && !json.isEmpty()) {
            ConverteDados conversor = new ConverteDados();
            DadosPokemon pokemon = conversor.obterDados(json, DadosPokemon.class);

            System.out.println("Nome: " + pokemon.nome());
            System.out.println("Altura: " + pokemon.altura());
            System.out.println("Peso: " + pokemon.peso());
        } else {
            System.out.println("Erro ao obter dados da API (JSON vazio ou nulo).");
        }
    }
}
