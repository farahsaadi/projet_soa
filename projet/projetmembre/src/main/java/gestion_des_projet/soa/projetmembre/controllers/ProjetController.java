package gestion_des_projet.soa.projetmembre.controllers;

import gestion_des_projet.soa.projetmembre.dto.ProjetDTO;
import gestion_des_projet.soa.projetmembre.entities.Projet;
import gestion_des_projet.soa.projetmembre.services.ProjetService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;


@Component
@Path("/projets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProjetController {

    private final ProjetService projetService;

    public ProjetController(ProjetService projetService) {
        this.projetService = projetService;
    }


    @GET
    @RolesAllowed({"ADMIN", "USER"})
    public Response getAllProjets() {
        List<ProjetDTO> projets = projetService.getAllProjets();
        return Response.ok(projets).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"ADMIN", "USER"})
    public Response getProjetById(@PathParam("id") Long id) {
        try {
            ProjetDTO projet = projetService.getProjetById(id);
            return Response.ok(projet).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @POST
    @RolesAllowed("ADMIN")
    public Response createProjet(@Valid Projet projet) {
        try {
            ProjetDTO createdProjet = projetService.createProjet(projet);
            return Response.status(Response.Status.CREATED).entity(createdProjet).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response updateProjet(@PathParam("id") Long id, @Valid Projet projet) {
        try {
            ProjetDTO updatedProjet = projetService.updateProjet(id, projet);
            return Response.ok(updatedProjet).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response deleteProjet(@PathParam("id") Long id) {
        try {
            projetService.deleteProjet(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @POST
    @Path("/{projetId}/membres/{membreId}")
    @RolesAllowed("ADMIN")
    public Response assignMembreToProjet(@PathParam("projetId") Long projetId,
                                         @PathParam("membreId") Long membreId) {
        try {
            ProjetDTO projet = projetService.assignMembreToProjet(projetId, membreId);
            return Response.ok(projet).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{projetId}/membres/{membreId}")
    @RolesAllowed("ADMIN")
    public Response removeMembreFromProjet(@PathParam("projetId") Long projetId,
                                           @PathParam("membreId") Long membreId) {
        try {
            ProjetDTO projet = projetService.removeMembreFromProjet(projetId, membreId);
            return Response.ok(projet).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }
}