package org.example.autoservice.converter;

import org.example.autoservice.dto.ServiceStationDto;
import org.example.autoservice.entity.ServiceStation;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ServiceStationConverter {

    public ServiceStationDto toDto(ServiceStation station) {
        List<String> categories = station.getCategories()
                .stream()
                .map(category -> category.getName())
                .toList();

        return new ServiceStationDto(
                station.getId(),
                station.getName(),
                station.getCity(),
                station.getAddress(),
                station.getRating(),
                categories
        );
    }

}