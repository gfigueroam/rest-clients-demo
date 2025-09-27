package org.spring.restclientsdemo.jsonplaceholder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class JsonPlaceholderConfig {
    @Bean("rest-client")
    public JsonPlaceholderService jsonPlaceholderRestService(@Value("${rest-client.url}")  String url) {

        RestClient restClient = RestClient.create(url);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build();
        return factory.createClient(JsonPlaceholderService.class);
    }

    //@Primary //to select a default
    @Bean("web-client")
    public JsonPlaceholderService jsonPlaceholderWebService(@Value("${rest-client.url}")  String url) {
        WebClient webClient = WebClient
                .builder()
                .baseUrl(url)
                .defaultStatusHandler(HttpStatusCode::isError, clientResponse -> {
                    throw new ResponseStatusException(clientResponse.statusCode());
                })
                .build();

        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(WebClientAdapter.create(webClient))
                .build();
        return factory.createClient(JsonPlaceholderService.class);
    }
}
