package org.example.autoservice.repository;

import org.example.autoservice.entity.Appointment;
import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByUser(User user);

    Optional<Appointment> findByStationAndAppointmentDateAndAppointmentTime(
            ServiceStation station,
            LocalDate appointmentDate,
            LocalTime appointmentTime
    );

}