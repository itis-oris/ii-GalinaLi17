package org.example.autoservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Appointment;
import org.example.autoservice.form.AppointmentForm;
import org.example.autoservice.service.AppointmentService;
import org.example.autoservice.service.CarService;
import org.example.autoservice.service.GeoLocationService;
import org.example.autoservice.service.ServiceStationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final CarService carService;
    private final ServiceStationService stationService;
    private final GeoLocationService geoLocationService;

    @GetMapping
    public String appointmentsPage(
            Authentication authentication,
            Model model
    ) {
        List<Appointment> appointments =
                appointmentService.getAppointmentsForUser(authentication.getName());

        model.addAttribute("appointments", appointments);
        return "appointments/list";
    }


    @GetMapping("/new")
    public String newAppointmentPage(
            Authentication authentication,
            HttpServletRequest request,
            Model model
    ) {
        String city = geoLocationService.detectCityByIp(request.getRemoteAddr());

        model.addAttribute("appointmentForm", new AppointmentForm());
        model.addAttribute("cars", carService.getCarsForUser(authentication.getName()));
        model.addAttribute("stations", stationService.getStationsByCity(city));
        model.addAttribute("city", city);

        return "appointments/form";
    }


    @PostMapping
    public String createAppointment(
            @Valid @ModelAttribute("appointmentForm") AppointmentForm appointmentForm,
            BindingResult bindingResult,
            Authentication authentication,
            HttpServletRequest request,
            Model model
    ) {
        String city = geoLocationService.detectCityByIp(request.getRemoteAddr());
        if (bindingResult.hasErrors()) {
            model.addAttribute("cars", carService.getCarsForUser(authentication.getName()));
            model.addAttribute("stations", stationService.getStationsByCity(city));
            model.addAttribute("city", city);
            return "appointments/form";
        }


        try {
            appointmentService.createAppointment(
                    appointmentForm,
                    authentication.getName(),
                    city
            );
        } catch (IllegalArgumentException exception) {
            model.addAttribute("appointmentError", exception.getMessage());
            model.addAttribute("cars", carService.getCarsForUser(authentication.getName()));
            model.addAttribute("stations", stationService.getStationsByCity(city));
            model.addAttribute("city", city);
            return "appointments/form";
        }


        return "redirect:/appointments";
    }

}