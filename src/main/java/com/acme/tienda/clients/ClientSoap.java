package com.acme.tienda.clients;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ClientSoap {

    private final WebClient webClient;

    public ClientSoap(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://run.mocky.io").build();
    }

    public String enviar(String soapXml) {
        return webClient.post()
                .uri("/v3/19217075-6d4e-4818-98bc-416d1feb7b84")
                .header("Content-Type", "text/xml")
                .bodyValue(soapXml)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}	
