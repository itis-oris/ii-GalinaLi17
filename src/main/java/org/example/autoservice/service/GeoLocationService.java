package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.client.GeoLocationClient;
import org.example.autoservice.client.GeoLocationResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GeoLocationService {
    private final GeoLocationClient geoLocationClient;

    public String detectCityByIp(String ip) {

        if (ip == null || ip.isBlank() || ip.equals("0:0:0:0:0:0:0:1") || ip.equals("127.0.0.1")) {
            return "Berlin";
        }


        GeoLocationResponse response = geoLocationClient.getLocationByIp(ip);
        if (response == null || response.getCity() == null || response.getCity().isBlank()) {
            return "Berlin";
        }

        return response.getCity();
    }

}