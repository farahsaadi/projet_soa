package gestion_des_projet.soa.projetmembre.controllers;

import gestion_des_projet.soa.projetmembre.dto.MembreDTO;
import gestion_des_projet.soa.projetmembre.entities.Membre;
import gestion_des_projet.soa.projetmembre.services.MembreService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Component
@Path("/membres")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MembreController {

    private final MembreService membreService;

    public MembreController(MembreService membreService) {
        this.membreService = membreService;
    }

    @GET
    @RolesAllowed("ADMIN")
    public Response getAllMembres() {
        List<MembreDTO> membres = membreService.getAllMembres();
        return Response.ok(membres).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response getMembreById(@PathParam("id") Long id) {
        try {
            MembreDTO membre = membreService.getMembreById(id);
            return Response.ok(membre).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @POST
    @RolesAllowed("ADMIN")
    public Response createMembre(@Valid Membre membre) {
        try {
            MembreDTO createdMembre = membreService.createMembre(membre);
            return Response.status(Response.Status.CREATED).entity(createdMembre).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response updateMembre(@PathParam("id") Long id, @Valid Membre membre) {
        try {
            MembreDTO updatedMembre = membreService.updateMembre(id, membre);
            return Response.ok(updatedMembre).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response deleteMembre(@PathParam("id") Long id) {
        try {
            membreService.deleteMembre(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }
}