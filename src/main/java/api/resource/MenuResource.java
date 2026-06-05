package api.resource;


import application.service.MenuService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.UUID;

@Path("/api/v1/menus")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class MenuResource {

        @Inject
        MenuService menuService;
        @Inject JsonWebToken jwt;

            //@RolesAllowed("user")


    @GET
    @RolesAllowed({"user","admin"})
    public Response getNavbar(){
        var roles = jwt.getGroups();
        return Response.ok(menuService.getNavigationTree()).build();
    }

    @DELETE
    @Path("/{id}")
    public  Response removeMenu(@PathParam("id")UUID id){
       menuService.sofDelete(id);
       return Response.noContent().build();
    }

}
