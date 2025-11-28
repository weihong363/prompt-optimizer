package com.ironion.prompt.optimizer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Value("${app.api.title:Prompt Interpreter API}")
    private String apiTitle;

    @Value("${app.api.description:Prompt Interpreter application API documentation}")
    private String apiDescription;

    @Value("${app.api.version:v1.0}")
    private String apiVersion;

    @Value("${app.api.contact.name:Prompt Interpreter Team}")
    private String contactName;

    @Value("${app.api.contact.email:support@ironion.com}")
    private String contactEmail;

    @Value("${app.api.license.name:Apache 2.0}")
    private String licenseName;

    @Value("${app.api.license.url:http://springdoc.org}")
    private String licenseUrl;

    @Bean
    public OpenAPI promptInterpreterOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(apiTitle)
                        .description(apiDescription)
                        .version(apiVersion)
                        .contact(new Contact()
                                .name(contactName)
                                .email(contactEmail))
                        .license(new License()
                                .name(licenseName)
                                .url(licenseUrl)));
    }
}
