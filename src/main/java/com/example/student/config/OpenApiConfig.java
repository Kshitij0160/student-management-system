package com.example.student.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Student Management API",
                version = "1.0",
                description = "APIs for managing students, marks and reports"
        )
)
public class OpenApiConfig {
}
