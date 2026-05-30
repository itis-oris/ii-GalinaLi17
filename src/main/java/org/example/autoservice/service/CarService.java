package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Car;
import org.example.autoservice.entity.User;
import org.example.autoservice.form.CarForm;
import org.example.autoservice.repository.CarRepository;
import org.example.autoservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;

    public List<Car> getCarsForUser(String email) {
        User user = getUserByEmail(email);
        return carRepository.findByUser(user);
    }

    public void createCar(CarForm form, String email) {
        User user = getUserByEmail(email);
        Car car = new Car();

        car.setBrand(form.getBrand());
        car.setModel(form.getModel());
        car.setProductionYear(form.getProductionYear());
        car.setPlateNumber(form.getPlateNumber());
        car.setUser(user);
        carRepository.save(car);
    }


    public Car getCarForEdit(Long id, String email) {
        User user = getUserByEmail(email);

        return carRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new IllegalArgumentException("Автомобиль не найден"));
    }


    public void updateCar(Long id, CarForm form, String email) {
        Car car = getCarForEdit(id, email);
        car.setBrand(form.getBrand());
        car.setModel(form.getModel());
        car.setProductionYear(form.getProductionYear());
        car.setPlateNumber(form.getPlateNumber());

        carRepository.save(car);
    }


    public void deleteCar(Long id, String email) {
        Car car = getCarForEdit(id, email);
        carRepository.delete(car);
    }


    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
    }
}