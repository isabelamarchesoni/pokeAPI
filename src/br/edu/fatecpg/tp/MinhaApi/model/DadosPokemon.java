package br.edu.fatecpg.tp.MinhaApi.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)  // ignora outros campos
public record DadosPokemon(
        @JsonAlias("name") String nome,
        @JsonAlias("height") int altura,
        @JsonAlias("weight") int peso
) {}
