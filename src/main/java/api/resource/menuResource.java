package api.resource;


import api.resource.dto.menuDTO;
import application.service.menuService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;
import java.util.UUID;

@Path("/api/v1/menus")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class menuResource {

        @Inject
        menuService menuService;

    @GET
    @RolesAllowed("admin")
    public Response getNavigationTree() {
        List<menuDTO> tree = menuService.getNavigationTree();
        return Response.ok(tree).build();
    }

    @DELETE
    @Path("/{id}")
    public  Response removeMenu(@PathParam("id")UUID id){
       menuService.sofDelete(id);
       return Response.noContent().build();
    }

}
