package org.example.autoservice.repository.custom;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.example.autoservice.entity.ServiceStation;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ServiceStationCustomRepositoryImpl implements ServiceStationCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public List<ServiceStation> searchStations(
            String city,
            Double minRating
    ) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<ServiceStation> query = cb.createQuery(ServiceStation.class);


        Root<ServiceStation> root = query.from(ServiceStation.class);
        List<Predicate> predicates = new ArrayList<>();

        if (city != null && !city.isBlank()) {
            predicates.add(cb.equal(root.get("city"), city));
        }


        if (minRating != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("rating"), minRating) );
        }

        query.where(predicates.toArray(new Predicate[0])
        );

        query.orderBy(cb.desc(root.get("rating")));


        return entityManager
                .createQuery(query)
                .getResultList();
    }

}