package com.posspole.produce.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  public OpenAPI api() {
    return new OpenAPI()
      .info(new Info()
        .title("Produce Service API")
        .version("v1")
        .description("Simple CRUD over Listings"));
  }
}
