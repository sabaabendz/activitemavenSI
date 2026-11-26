package tn.esprit.nomprenomclasse3.activitemaven.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration de Swagger / OpenAPI.
 * Swagger génère automatiquement une interface web pour tester l'API.
 * Accès : http://localhost:8081/api/swagger-ui.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Architecture des SI — API Location de Véhicules")
                        .description("API REST pour la gestion d'une flotte de véhicules : agences, clients, réservations, contrats, paiements et maintenance.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("ESPRIT School")
                                .email("contact@esprit.tn")));
    }
}
