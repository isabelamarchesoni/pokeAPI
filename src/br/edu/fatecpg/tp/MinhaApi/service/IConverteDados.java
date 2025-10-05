package br.edu.fatecpg.tp.MinhaApi.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}