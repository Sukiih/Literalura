package com.example.LiterAlura.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {
    public String obtenerDatos(String url){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response = null;
        try {
            System.out.println("Realizando solicitud a la URL: " + url);
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Código de respuesta: " + response.statusCode() + " | Contenido recibido: " + response.body());
        } catch (IOException e) {
            throw new RuntimeException("Error de entrada/salida al solicitar datos: " + e.getMessage(), e);
        } catch (InterruptedException e) {
            throw new RuntimeException("La solicitud fue interrumpida: " + e.getMessage(), e);
        }
        String json = response.body();
        return json;
    }
}

