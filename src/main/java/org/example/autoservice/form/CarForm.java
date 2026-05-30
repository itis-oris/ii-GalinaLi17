package org.example.autoservice.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarForm {

    @NotBlank(message = "Введите марку автомобиля")
    private String brand;

    @NotBlank(message = "Введите модель автомобиля")
    private String model;

    @Min(value = 1950, message = "Год должен быть не меньше 1950")
    @Max(value = 2026, message = "Год должен быть не больше 2026")
    private Integer productionYear;


    @NotBlank(message = "Введите номер автомобиля")
    private String plateNumber;
}