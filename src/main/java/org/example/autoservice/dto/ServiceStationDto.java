package org.example.autoservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.io.Serializable;
import java.util.List;

@Getter
@AllArgsConstructor
public class ServiceStationDto implements Serializable {
    private Long id;
    private String name;
    private String city;
    private String address;
    private Double rating;
    private List<String> categories;
}