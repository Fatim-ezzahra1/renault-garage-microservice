package com.renault;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "My API",
                version = "1.0",
                description = "API documentation for My Application"
        )
)
public class RenaultApplication {

	public static void main(String[] args) {
        SpringApplication.run(RenaultApplication.class, args);
        System.out.println("Garage Microservice démarré. Accéder à http://localhost:8080/swagger-ui.html pour la doc API");
        System.out.println("Accéder à la console H2 via http://localhost:8080/h2-console");
	}

}
