package org.example.autoservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String brand;
    private String model;
    private Integer productionYear;
    private String plateNumber;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}