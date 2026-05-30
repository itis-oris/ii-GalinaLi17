package org.example.autoservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;



@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String email;
    private String password;


    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(
            name = "users_roles",

            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;

    @OneToMany(mappedBy = "user")
    private List<Car> cars = new ArrayList<>();


    @OneToMany(mappedBy = "user")
    private List<Appointment> appointments = new ArrayList<>();

}