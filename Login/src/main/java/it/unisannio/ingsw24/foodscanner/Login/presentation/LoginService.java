package it.unisannio.ingsw24.foodscanner.Login.presentation;

import it.unisannio.ingsw24.foodscanner.Login.logic.LoginLogic;
import it.unisannio.ingsw24.carcenter.maintenance.logic.MaintenanceLogicImpl;
import it.unisannio.ingsw24.carcenter.entities.cars.Maintenance;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.GET;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;


import java.net.URI;
import java.util.ArrayList;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/maintenances")
//@RestController
//@RequestMapping(path = "/maintenances")
public class MaintenanceService {
    MaintenanceLogic logic;

    public MaintenanceService() {
        logic = new MaintenanceLogicImpl();
    }



    @POST
    @RolesAllowed({"ADMIN"})
    public Response createMaintenance(Maintenance maintenance) {
        Long createdMaintenanceId = logic.createMaintenance(maintenance);
        if (createdMaintenanceId != null) {
            URI uri = UriBuilder.fromPath("/maintenances/{id}").build(createdMaintenanceId);
            return Response.created(uri).build();
        } else {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"ADMIN", "USER"})
    public Response getMaintenance(@PathParam("id") Long id) {
        Maintenance maintenanceByFrameNumber = logic.getMaintenance(id);
        return Response.ok(maintenanceByFrameNumber).build();
    }

    @GET
    @RolesAllowed({"ADMIN"})
    public Response searchMaintenancesByCar(@QueryParam("carPlate") String carPlate) {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        String username = securityContext.getAuthentication().getName();
        System.out.println("username in method = " + username);

        ArrayList<Maintenance> maintenances;
        if (carPlate == null) {
            maintenances = logic.getAllMaintenances();
        } else {
            maintenances = logic.searchMaintenancesByCarPlate(carPlate);

        }
        return Response.ok(maintenances).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    public Response updateMaintenance(@PathParam("id") Long id, Maintenance maintenance) {
        Maintenance maintenanceUpdated = logic.updateMaintenance(id, maintenance);
        return Response.ok(maintenanceUpdated).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    public Response deleteMaintenance(@PathParam("id") Long id) {
        boolean b = logic.deleteMaintenance(id);
        if (b) {
            return Response.noContent().build();
        } else {
            return Response.serverError().build();
        }
    }

}
