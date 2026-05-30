package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.autoservice.converter.ServiceStationConverter;
import org.example.autoservice.dto.ServiceStationDto;
import org.example.autoservice.entity.ServiceStation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class CachedStationService {

    private final ServiceStationService stationService;
    private final ServiceStationConverter stationConverter;


    @Cacheable(
            value = "stationDtosByCityAndCategory",
            key = "#city + ':' + (#categoryId == null ? 'all' : #categoryId)"
    )

    public List<ServiceStationDto> getStationDtosByCityAndCategory(
            String city,
            Long categoryId
    ) {

        log.info("Loading station DTOs from database for city={}, categoryId={}", city, categoryId);
        List<ServiceStation> stations =
                stationService.getStationsByCityAndCategory(city, categoryId);


        return stations.stream()
                .map(stationConverter::toDto)
                .toList();
    }

}