package gestion_des_projet.soa.projetmembre.config;

import gestion_des_projet.soa.projetmembre.controllers.AuthController;
import gestion_des_projet.soa.projetmembre.controllers.MembreController;
import gestion_des_projet.soa.projetmembre.controllers.ProjetController;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.springframework.context.annotation.Configuration;

import jakarta.ws.rs.ApplicationPath;

@Configuration
@ApplicationPath("/api")
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        // Enregistrer les contrôleurs
        register(AuthController.class);
        register(MembreController.class);
        register(ProjetController.class);

        // Enregistrer Jackson pour la sérialisation JSON
        register(JacksonFeature.class);



        // Afficher les ressources enregistrées
        System.out.println("✅ Jersey Resources enregistrées:");
        getClasses().forEach(cls -> System.out.println("   - " + cls.getName()));
    }
}