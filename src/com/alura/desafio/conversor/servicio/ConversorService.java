package com.alura.desafio.conversor.servicio;

import com.alura.desafio.conversor.dto.MonedaAPI;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ConversorService {
    public Map<String, Double> obtineTasa(String base){
               String apiKey = "ca2e5a548865d433bd3b94d0";
               URI exchangeAPi = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + base);

               try{
                   HttpClient client = HttpClient.newHttpClient();
                   HttpRequest request = HttpRequest.newBuilder().uri(exchangeAPi).GET().build();
                   HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                   MonedaAPI result = new Gson().fromJson(response.body(), MonedaAPI.class);

                   return result.conversion_rates();
               } catch (Exception e) {
                   System.out.println("Error al obtener tasas:" + e.getMessage());
               }

        return null;
    }

    public double covierte(double cantidad, String base, String destino){
        ConversorService datos = new ConversorService();
        Map<String, Double> tasas = datos.obtineTasa(base);
        double tasa = tasas.get(destino);
        return cantidad * tasa;
    }
}
