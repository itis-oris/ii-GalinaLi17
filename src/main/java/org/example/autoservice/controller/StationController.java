package org.example.autoservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.service.GeoLocationService;
import org.example.autoservice.service.ServiceCategoryService;
import org.example.autoservice.service.ServiceStationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class StationController {

    private final ServiceStationService stationService;
    private final ServiceCategoryService categoryService;

    private final GeoLocationService geoLocationService;

    @GetMapping("/stations")
    public String stationsPage(
            HttpServletRequest request,


            @RequestParam(required = false)
            Double minRating,
            Model model
    ) {

        String ip = request.getRemoteAddr();
        String city =
                geoLocationService.detectCityByIp(ip);

        List<ServiceStation> stations;

        if (minRating != null) {

            stations =
                    stationService.searchStations(
                            city,
                            minRating
                    );

        } else {
            stations =
                    stationService.getStationsByCity(city);
        }

        model.addAttribute("city", city);
        model.addAttribute("stations", stations);
        model.addAttribute(
                "categories",
                categoryService.getAllCategories()
        );
        model.addAttribute("minRating", minRating);

        return "stations/list";
    }


    @GetMapping("/stations/{id}")
    public String stationDetailsPage(
            @PathVariable Long id,
            Model model
    ) {
        ServiceStation station =
                stationService.getStationById(id);
        model.addAttribute("station", station);
        return "stations/details";
    }
}