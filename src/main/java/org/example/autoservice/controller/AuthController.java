package org.example.autoservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.autoservice.form.RegisterForm;
import org.example.autoservice.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }


    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerForm", new RegisterForm());

        return "auth/register";
    }


    @PostMapping("/register")
    public String register(
            @Valid RegisterForm registerForm,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        try {
            userService.register(registerForm);
        } catch (IllegalArgumentException exception) {
            model.addAttribute("registrationError", exception.getMessage());

            return "auth/register";
        }
        return "redirect:/login";
    }
}