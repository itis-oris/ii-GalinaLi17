package org.example.autoservice.config;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.Role;
import org.example.autoservice.entity.RoleName;
import org.example.autoservice.entity.ServiceCategory;
import org.example.autoservice.repository.RoleRepository;
import org.example.autoservice.repository.ServiceCategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final ServiceCategoryRepository categoryRepository;


    @Override
    public void run(String... args)  {

        createRoleIfNotExists(RoleName.ROLE_USER);
        createRoleIfNotExists(RoleName.ROLE_ADMIN);


        List<String> categoryNames = List.of(
                "Диагностика",
                "Замена масла",
                "Шиномонтаж",
                "Тормозная система",
                "Ремонт двигателя",
                "Ремонт подвески",
                "Развал-схождение",
                "Замена аккумулятора",
                "Ремонт электрики",
                "Замена фильтров",
                "Кузовной ремонт",
                "Покраска",
                "Компьютерная диагностика"
        );

        for (String categoryName : categoryNames) {
            createCategoryIfNotExists(categoryName);
        }

    }

    private void createRoleIfNotExists(RoleName roleName) {

        if (roleRepository.findByName(roleName).isEmpty()) {
            Role role = new Role();
            role.setName(roleName);
            roleRepository.save(role);
        }

    }

    private void createCategoryIfNotExists(String categoryName) {

        if (categoryRepository.findByName(categoryName).isEmpty()) {
            ServiceCategory category = new ServiceCategory();
            category.setName(categoryName);
            categoryRepository.save(category);
        }
    }

}