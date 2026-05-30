package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Appointment;
import org.example.autoservice.entity.Car;
import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.entity.User;
import org.example.autoservice.form.AppointmentForm;
import org.example.autoservice.repository.AppointmentRepository;
import org.example.autoservice.repository.CarRepository;
import org.example.autoservice.repository.ServiceStationRepository;
import org.example.autoservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    private final ServiceStationRepository stationRepository;

    public List<Appointment> getAppointmentsForUser(String email) {
        User user = getUserByEmail(email);
        return appointmentRepository.findByUser(user);

    }



    public void createAppointment(
            AppointmentForm form,
            String email,
            String city
    ) {

        User user = getUserByEmail(email);
        Car car = carRepository.findByIdAndUser(form.getCarId(), user)
                .orElseThrow(() -> new IllegalArgumentException("Автомобиль не найден"));

        ServiceStation station = stationRepository.findById(form.getStationId())
                .orElseThrow(() -> new IllegalArgumentException("Автосервис не найден"));


        if (!station.getCity().equalsIgnoreCase(city)) {
            throw new IllegalArgumentException("Можно записаться только в автосервис вашего города");
        }

        boolean slotBusy = appointmentRepository
                .findByStationAndAppointmentDateAndAppointmentTime(
                        station,
                        form.getAppointmentDate(),
                        form.getAppointmentTime()
                )
                .isPresent();

        if (slotBusy) {
            throw new IllegalArgumentException("Это время уже занято");
        }
        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setCar(car);
        appointment.setStation(station);
        appointment.setAppointmentDate(form.getAppointmentDate());
        appointment.setAppointmentTime(form.getAppointmentTime());
        appointment.setStatus("CREATED");


        appointmentRepository.save(appointment);
    }


    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
    }

}