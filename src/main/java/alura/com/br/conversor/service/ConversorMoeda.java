package alura.com.br.conversor.service;

import alura.com.br.conversor.model.Moeda;
import com.google.gson.Gson;

public class ConversorMoeda {

    private final String API_KEY = System.getenv("EXCHANGEAPIKEY");
    private final String URL_BASE = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";
    private ConsumoApi consumoApi = new ConsumoApi();
    private Gson gson = new Gson();

    public Moeda consultarConversao(String moedaOrigem, String moedaDestino) {
        String url = URL_BASE + moedaOrigem + "/" + moedaDestino;
        String json = consumoApi.obterDados(url);
        Moeda moeda = gson.fromJson(json, Moeda.class);
        return moeda;
    }
}