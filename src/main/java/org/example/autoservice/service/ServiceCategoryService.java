package org.example.autoservice.service;

import lombok.RequiredArgsConstructor;
import org.example.autoservice.entity.ServiceCategory;
import org.example.autoservice.repository.ServiceCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCategoryService {

    private final ServiceCategoryRepository categoryRepository;
    public List<ServiceCategory> getAllCategories() {
        return categoryRepository.findAll();
    }
}