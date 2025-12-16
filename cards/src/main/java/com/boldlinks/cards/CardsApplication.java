package com.boldlinks.cards;

import com.boldlinks.cards.dto.CardsContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
/*@ComponentScans({ @ComponentScan("com.boldlinks.cards.controller") })
@EnableJpaRepositories("com.boldlinks.cards.repository")
@EntityScan("com.boldlinks.cards.model")*/
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Cards microservice REST API Documentation",
				description = "SwitchMFB Cards microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Raheem Yaqub Adesola",
						email = "yaqub.adesola@gmail.com",
						url = "https://www.boldlinks.com.ng"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.boldlinks.com.ng"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "SwitchMFB Cards microservice REST API Documentation",
				url = "https://www.boldlinks.com/swagger-ui.html"
		)
)
@EnableConfigurationProperties(value = CardsContactInfoDto.class)
public class CardsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardsApplication.class, args);
	}
}
