package org.example.autoservice.repository.custom;

import org.example.autoservice.entity.ServiceStation;
import java.util.List;

public interface ServiceStationCustomRepository {
    List<ServiceStation> searchStations(
            String city,
            Double minRating
    );

}