package org.example.autoservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI autoserviceOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                                .title("AutoService Finder API")
                                .description("""
                                        REST API для поиска автосервисов,
                                        фильтрации и записи в автосервисы
                                        """)

                                .version("1.0")
                                .contact(new Contact()
                                                .name("Galina")
                                                .email("support@autoservice.local"))

                );
    }
}