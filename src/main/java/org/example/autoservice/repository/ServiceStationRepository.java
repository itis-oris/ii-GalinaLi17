package org.example.autoservice.repository;

import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.repository.custom.ServiceStationCustomRepository;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ServiceStationRepository extends JpaRepository<ServiceStation, Long>, ServiceStationCustomRepository {

    List<ServiceStation> findByCity(String city);


    @Query("""
            select distinct s
            from ServiceStation s
            left join s.categories c
            where s.city = :city
            and (:categoryId is null or c.id = :categoryId)
            """)
    List<ServiceStation> findByCityAndCategory(
            @Param("city") String city,
            @Param("categoryId") Long categoryId
    );


    @Query("""
            select s
            from ServiceStation s
            where s.rating >= :minRating
            order by s.rating desc
            """)
    List<ServiceStation> findByMinRating(
            @Param("minRating") Double minRating

    );

}