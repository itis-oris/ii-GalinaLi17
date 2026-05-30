package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Role;
import org.example.autoservice.entity.RoleName;
import org.example.autoservice.entity.User;
import org.example.autoservice.form.RegisterForm;
import org.example.autoservice.repository.RoleRepository;
import org.example.autoservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    public void register(RegisterForm form) {
        if (userRepository.findByEmail(form.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }


        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new IllegalStateException("Роль ROLE_USER не найдена"));

        User user = new User();
        user.setFirstName(form.getFirstName());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRoles(Set.of(userRole));


        userRepository.save(user);
    }

}