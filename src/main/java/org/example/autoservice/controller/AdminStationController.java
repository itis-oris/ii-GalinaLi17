package org.example.autoservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.ServiceStation;
import org.example.autoservice.form.ServiceStationForm;
import org.example.autoservice.service.ServiceCategoryService;
import org.example.autoservice.service.ServiceStationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/stations")
public class AdminStationController {
    private final ServiceStationService stationService;
    private final ServiceCategoryService categoryService;

    @GetMapping
    public String adminStationsPage(Model model) {
        model.addAttribute("stations", stationService.getAllStations());
        return "admin/stations/list";
    }


    @GetMapping("/new")
    public String newStationPage(Model model) {
        model.addAttribute("stationForm", new ServiceStationForm());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/stations/form";

    }

    @PostMapping
    public String createStation(
            @Valid @ModelAttribute("stationForm") ServiceStationForm stationForm,
            BindingResult bindingResult,
            Model model

    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/stations/form";
        }


        stationService.createStation(stationForm);
        return "redirect:/admin/stations";
    }
    @GetMapping("/{id}/edit")
    public String editStationPage(
            @PathVariable Long id,
            Model model
    ) {
        ServiceStation station = stationService.getStationById(id);

        ServiceStationForm form = new ServiceStationForm();
        form.setName(station.getName());
        form.setCity(station.getCity());
        form.setAddress(station.getAddress());
        form.setRating(station.getRating());
        form.setCategoryIds(
                station.getCategories()
                        .stream()
                        .map(category -> category.getId())
                        .collect(Collectors.toSet())
        );

        model.addAttribute("stationForm", form);
        model.addAttribute("stationId", id);
        model.addAttribute("categories", categoryService.getAllCategories());


        return "admin/stations/edit";
    }


    @PostMapping("/{id}/edit")
    public String updateStation(
            @PathVariable Long id,
            @Valid @ModelAttribute("stationForm") ServiceStationForm stationForm,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("stationId", id);
            model.addAttribute("categories", categoryService.getAllCategories());
            return "admin/stations/edit";
        }

        stationService.updateStation(id, stationForm);

        return "redirect:/admin/stations";
    }



    @PostMapping("/{id}/delete")
    public String deleteStation(@PathVariable Long id) {
        stationService.deleteStation(id);
        return "redirect:/admin/stations";
    }
}