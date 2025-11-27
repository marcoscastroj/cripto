package com.unifacisa.cripto.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Pedra - Papel - Tesoura")
                        .version("1.0")
                        .description("API do jogo com AES + Autenticação + Histórico")
                        .contact(new Contact()
                                .name("Seu Nome")
                                .email("seuemail@example.com")
                        )
                );
    }
}
