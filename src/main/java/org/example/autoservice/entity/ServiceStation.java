package org.example.autoservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Getter
@Setter
@Entity
@Table(name = "service_stations")
public class ServiceStation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String city;
    private String address;
    private Double rating;

    @ManyToMany
    @JoinTable(
            name = "stations_categories",
            joinColumns = @JoinColumn(name = "station_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )

    private Set<ServiceCategory> categories = new HashSet<>();



    @OneToMany(mappedBy = "station")
    private List<Appointment> appointments = new ArrayList<>();

}