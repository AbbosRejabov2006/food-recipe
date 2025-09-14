package uz.app.food_recipe.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;


@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "LMS System",
                description = "API for LMS system",
                version = "1.0",
                contact = @Contact(
                        name = "PDP_G43",
                        email = "rejabovabbos605@gmail.com"

                )
        ),
        servers = {

                @Server(
                        description = "Global ENV",
                        url = "http://95.130.227.19:8080/api"
                ),@Server(
                        description = "Global ENV",
                        url = "http://localhost:8080/api"
                ),@Server(
                        description = "Global ENV",
                        url = "http://10.10.3.107:8080/api"
                )


        },
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT scientification",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
