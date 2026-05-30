package org.example.autoservice.form;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;


@Getter
@Setter
public class AppointmentForm {

    @NotNull(message = "Выберите автомобиль")
    private Long carId;

    @NotNull(message = "Выберите автосервис")
    private Long stationId;

    @NotNull(message = "Выберите дату")
    @FutureOrPresent(message = "Дата записи не может быть в прошлом")
    private LocalDate appointmentDate;

    @NotNull(message = "Выберите время")
    private LocalTime appointmentTime;

}