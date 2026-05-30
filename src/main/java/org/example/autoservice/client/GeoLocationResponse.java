package org.example.autoservice.client;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class GeoLocationResponse {

    private String status;
    private String country;
    private String regionName;
    private String city;
    private String query;
}