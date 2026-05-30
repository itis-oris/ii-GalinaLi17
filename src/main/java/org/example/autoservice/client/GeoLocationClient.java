package org.example.autoservice.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
@RequiredArgsConstructor
public class GeoLocationClient {

    private final RestClient restClient;

    public GeoLocationResponse getLocationByIp(String ip) {


        return restClient
                .get()
                .uri("http://ip-api.com/json/{ip}", ip)
                .retrieve()
                .body(GeoLocationResponse.class);
    }

}