package org.example.autoservice.form;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;


@Getter
@Setter
public class ServiceStationForm {

    @NotBlank(message = "Введите название")
    private String name;


    @NotBlank(message = "Введите город")
    private String city;

    @NotBlank(message = "Введите адрес")
    private String address;

    @NotNull(message = "Введите рейтинг")
    @DecimalMin(value = "1.0", message = "Рейтинг должен быть не меньше 1.0")
    @DecimalMax(value = "5.0", message = "Рейтинг должен быть не больше 5.0")
    private Double rating;


    @NotEmpty(message = "Выберите хотя бы одну услугу")
    private Set<Long> categoryIds;
}