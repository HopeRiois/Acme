package com.acme.tienda.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuración de WebClient para la aplicación.
 * - webClientBuilder(): builder genérico (ajusta tamaño de buffer para cargas grandes).
 * - soapWebClient: WebClient preconfigurado para llamadas SOAP (text/xml).
 *
 * Propiedades opcionales:
 * - soap.client.base-url (ej: https://soap.example.com)
 */
@Configuration
public class WebClientConfiguration {

    @Bean
    public WebClient.Builder webClientBuilder() {
        ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(config -> config.defaultCodecs().maxInMemorySize(16 * 1024 * 1024))
                .build();

        return WebClient.builder()
                .exchangeStrategies(strategies);
    }

    @Bean(name = "soapWebClient")
    public WebClient soapWebClient(WebClient.Builder builder,
                                   @Value("${soap.client.base-url:}") String baseUrl) {
        WebClient.Builder b = builder
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.TEXT_XML_VALUE + ";charset=UTF-8")
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.TEXT_XML_VALUE);

        if (baseUrl != null && !baseUrl.isBlank()) {
            b = b.baseUrl(baseUrl);
        }

        return b.build();
    }
}
