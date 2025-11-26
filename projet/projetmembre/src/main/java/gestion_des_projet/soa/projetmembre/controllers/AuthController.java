package gestion_des_projet.soa.projetmembre.controllers;

import gestion_des_projet.soa.projetmembre.dto.AuthResponse;
import gestion_des_projet.soa.projetmembre.dto.LoginRequest;
import gestion_des_projet.soa.projetmembre.dto.MembreDTO;
import gestion_des_projet.soa.projetmembre.entities.Membre;
import gestion_des_projet.soa.projetmembre.entities.Role;
import gestion_des_projet.soa.projetmembre.repositories.MembreRepository;
import gestion_des_projet.soa.projetmembre.security.JwtUtil;
import gestion_des_projet.soa.projetmembre.services.MembreService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;
import gestion_des_projet.soa.projetmembre.dto.RegisterRequest;
import org.springframework.web.bind.annotation.CrossOrigin;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Map;
import java.util.Optional;
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@Component
@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final MembreRepository membreRepository;
    private final MembreService membreService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                          MembreRepository membreRepository, MembreService membreService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.membreRepository = membreRepository;
        this.membreService = membreService;
        System.out.println("✅ AuthController initialisé avec path: /auth");
    }

    @POST
    @Path("/login")
    public Response login(@Valid LoginRequest loginRequest) {
        System.out.println("🔵 Login appelé pour: " + loginRequest.getEmail());
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getMotDePasse())
            );

            String token = jwtUtil.generateToken(loginRequest.getEmail());

            Optional<Membre> membreOpt = membreRepository.findByEmail(loginRequest.getEmail());
            if (!membreOpt.isPresent()) {
                throw new RuntimeException("Utilisateur non trouvé");
            }
            Membre membre = membreOpt.get();

            MembreDTO membreDTO = new MembreDTO(
                    membre.getId(),
                    membre.getNom(),
                    membre.getPrenom(),
                    membre.getEmail(),
                    membre.getRole()
            );

            return Response.ok(new AuthResponse(token, membreDTO)).build();
        } catch (Exception e) {
            System.err.println("❌ Erreur login: " + e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Email ou mot de passe incorrect")
                    .build();
        }
    }

    @POST
    @Path("/register")
    public Response register(RegisterRequest request) {
        System.out.println("🔵 Register appelé pour: " + request.getEmail());
        try {
            Membre membre = new Membre();
            membre.setNom(request.getNom());
            membre.setPrenom(request.getPrenom());
            membre.setEmail(request.getEmail());
            membre.setMotDePasse(request.getMotDePasse());

            // Gérer le role
            if (request.getRole() != null && !request.getRole().isEmpty()) {
                membre.setRole(Role.valueOf(request.getRole().toUpperCase()));
            } else {
                membre.setRole(Role.USER);
            }

            MembreDTO createdMembre = membreService.createMembre(membre);
            System.out.println("✅ Membre créé avec ID: " + createdMembre.getId());
            return Response.status(Response.Status.CREATED).entity(createdMembre).build();
        } catch (Exception e) {
            System.err.println("❌ Erreur register: " + e.getMessage());
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        return "AuthController fonctionne !";
    }
}