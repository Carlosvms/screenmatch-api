package br.com.alura.screenmatch.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ConsultaGemini {

    private static final String[] MODELOS = {"gemini-3.5-flash-lite", "gemini-3.8-flash"};
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String obterTraducao(String texto) {
        if (texto == null || texto.isBlank()) {
            return "";
        }

        String apiKey = System.getenv("GEMINI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            apiKey = System.getenv("GOOGLE_API_KEY");
        }

        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("Aviso: Chave GEMINI_API_KEY não encontrada nas variáveis de ambiente. Mantendo texto original.");
            return texto;
        }

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        String prompt = "Traduza apenas a sinopse a seguir para o português do Brasil com naturalidade, sem introduções, explicações ou aspas adicionais:\n" + texto;

        for (String modelo : MODELOS) {
            try {
                ObjectNode rootNode = MAPPER.createObjectNode();
                ArrayNode contentsArray = rootNode.putArray("contents");
                ObjectNode contentObject = contentsArray.addObject();
                ArrayNode partsArray = contentObject.putArray("parts");
                partsArray.addObject().put("text", prompt);

                String payload = MAPPER.writeValueAsString(rootNode);

                String uri = "https://generativelanguage.googleapis.com/v1beta/models/"
                        + modelo + ":generateContent?key=" + apiKey;

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(uri))
                        .header("Content-Type", "application/json")
                        .timeout(Duration.ofSeconds(15))
                        .POST(HttpRequest.BodyPublishers.ofString(payload))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    JsonNode root = MAPPER.readTree(response.body());
                    JsonNode candidates = root.path("candidates");
                    if (!candidates.isEmpty()) {
                        String traducao = candidates.get(0)
                                .path("content")
                                .path("parts")
                                .get(0)
                                .path("text")
                                .asText();
                        if (traducao != null && !traducao.isBlank()) {
                            return traducao.trim();
                        }
                    }
                } else {
                    System.err.println("Aviso: Falha com modelo " + modelo + " (status " + response.statusCode() + "). Tentando próximo...");
                }
            } catch (Exception e) {
                System.err.println("Aviso: Erro ao consultar modelo " + modelo + ": " + e.getMessage());
            }
        }

        return texto;
    }
}
