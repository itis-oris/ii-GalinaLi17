package org.example.autoservice.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.dto.ServiceStationDto;
import org.example.autoservice.service.CachedStationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequiredArgsConstructor
@Tag(

        name = "Service Stations",
        description = "REST API для автосервисов"
)
public class ServiceStationRestController {

    private final CachedStationService cachedStationService;

    @GetMapping("/api/stations")
    @Operation(
            summary = "Получить список автосервисов",
            description = "Возвращает список автосервисов по городу и категории"
    )

    public List<ServiceStationDto> getStations(
            @RequestParam String city,
            @RequestParam(required = false) Long categoryId
    ) {

        return cachedStationService.getStationDtosByCityAndCategory(city, categoryId);
    }

}