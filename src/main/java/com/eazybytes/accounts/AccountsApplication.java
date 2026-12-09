package com.eazybytes.accounts;

import com.eazybytes.accounts.dto.AccountsContactInfo;
import com.eazybytes.accounts.service.clients.CardsClient;
import com.eazybytes.accounts.service.clients.LoansClient;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(group = "loans", types = LoansClient.class)
@ImportHttpServices(group = "cards", types = CardsClient.class)
@EnableConfigurationProperties(value = AccountsContactInfo.class)
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts API",
				version = "1.0",
				description = "Documentation Accounts API Microservice v1.0",
				contact = @Contact(
						name = "John Estefanos",
						email = "johnrstefanos@gmail.com"
				)
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
