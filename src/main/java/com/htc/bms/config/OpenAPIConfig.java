package com.htc.bms.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Bank Management System API", version = "v1.0", 
					contact = @Contact(name = "Bank Support Team", email = "htcbank@htcinc.com", url = "https://www.htcbank.com")),
					servers = {
								@Server(description = "Local Environment", url = "http://localhost:8080"),
								@Server(description = "Testing Environment", url = "http://test-api.htcbank.com"),
								@Server(description = "Production Environment", url = "https://api.htcbank.com") }, 
					
					security = @SecurityRequirement(name = "bearerAuth"))

@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")

public class OpenAPIConfig {
}