package org.example.autoservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Car;
import org.example.autoservice.form.CarForm;
import org.example.autoservice.service.CarService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    @GetMapping
    public String carsPage(
            Authentication authentication,
            Model model
    ) {
        List<Car> cars = carService.getCarsForUser(authentication.getName());
        model.addAttribute("cars", cars);

        return "cars/list";
    }


    @GetMapping("/new")
    public String newCarPage(Model model) {
        model.addAttribute("carForm", new CarForm());

        return "cars/form";
    }


    @PostMapping
    public String createCar(
            @Valid @ModelAttribute("carForm") CarForm carForm,
            BindingResult bindingResult,
            Authentication authentication
    ) {

        if (bindingResult.hasErrors()) {
            return "cars/form";
        }


        carService.createCar(carForm, authentication.getName());

        return "redirect:/cars";
    }

    @GetMapping("/{id}/edit")
    public String editCarPage(
            @PathVariable Long id,
            Authentication authentication,
            Model model
    ) {
        Car car = carService.getCarForEdit(id, authentication.getName());
        CarForm form = new CarForm();

        form.setBrand(car.getBrand());
        form.setModel(car.getModel());
        form.setProductionYear(car.getProductionYear());
        form.setPlateNumber(car.getPlateNumber());

        model.addAttribute("carForm", form);
        model.addAttribute("carId", id);


        return "cars/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateCar(
            @PathVariable Long id,
            @Valid @ModelAttribute("carForm") CarForm carForm,
            BindingResult bindingResult,
            Authentication authentication,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("carId", id);

            return "cars/edit";
        }
        carService.updateCar(id, carForm, authentication.getName());

        return "redirect:/cars";
    }


    @PostMapping("/{id}/delete")
    public String deleteCar(
            @PathVariable Long id,
            Authentication authentication
    ) {
        carService.deleteCar(id, authentication.getName());
        return "redirect:/cars";
    }

}