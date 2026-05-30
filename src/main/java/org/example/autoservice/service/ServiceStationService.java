package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.repository.ServiceStationRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.example.autoservice.form.ServiceStationForm;
import org.springframework.cache.annotation.CacheEvict;
import org.example.autoservice.entity.ServiceCategory;
import org.example.autoservice.repository.ServiceCategoryRepository;
import java.util.HashSet;
import java.util.Set;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceStationService {

    private final ServiceStationRepository stationRepository;
    private final ServiceCategoryRepository categoryRepository;


    public List<ServiceStation> getAllStations() {

        log.info("Loading all stations from database");
        return stationRepository.findAll();
    }


    public List<ServiceStation> getStationsByCity(
            String city
    ) {
        log.info(
                "Loading stations for city {} from database",
                city
        );

        return stationRepository.findByCity(city);
    }


    public List<ServiceStation> getStationsByCityAndCategory(
            String city,
            Long categoryId
    ) {
        return stationRepository.findByCityAndCategory(
                city,
                categoryId

        );
    }


    public List<ServiceStation> searchStations(
            String city,
            Double minRating
    ) {
        return stationRepository.searchStations(
                city,
                minRating
        );
    }

    public ServiceStation getStationById(Long id) {
        return stationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Автосервис не найден"));
    }


    public void createStation(ServiceStationForm form) {
        Set<ServiceCategory> categories = new HashSet<>(categoryRepository.findAllById(form.getCategoryIds()));

        ServiceStation station = new ServiceStation();

        station.setName(form.getName());
        station.setCity(form.getCity());
        station.setAddress(form.getAddress());
        station.setRating(form.getRating());
        station.setCategories(categories);
        stationRepository.save(station);
    }


    public void updateStation(Long id, ServiceStationForm form) {
        ServiceStation station = getStationById(id);

        Set<ServiceCategory> categories = new HashSet<>(categoryRepository.findAllById(form.getCategoryIds()));
        station.setName(form.getName());
        station.setCity(form.getCity());
        station.setAddress(form.getAddress());
        station.setRating(form.getRating());
        station.setCategories(categories);
        stationRepository.save(station);
    }


    public void deleteStation(Long id) {
        ServiceStation station = getStationById(id);

        stationRepository.delete(station);
    }
}