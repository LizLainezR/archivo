package api.resource;

import api.resource.dto.request.projectCreateRequestDTO;
import api.resource.dto.response.projectResponseDTO;
import api.resource.dto.response.projectStatusResponseDTO;
import application.service.projectService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/v1/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name="Proyectos" , description = "Operaciones para la gestion de proyectos, asignacion de tareas y consulta de estados")
public class projectResource {

    @Inject
    projectService projectService;

    @Inject
    JsonWebToken jwt;

//    @GET
//    public Response findAll() {
//        return Response.ok(projectService.findAll()).build();
//    }
//
//    @GET
//    @Path("/{id}")
//    public Response findById(@PathParam("id") UUID id) {
//        return Response.ok(projectService.findById(id)).build();
//    }
//
//    @GET
//    @Path("/status/{statusId}")
//    public Response findByStatus(@PathParam("statusId") UUID statusId) {
//        return Response.ok(projectService.findByStatus(statusId)).build();
//    }
//
    @POST
   @RolesAllowed("admin")
    @Tag(name ="Proyectos" ,description ="Creación y administración de proyectos" )
    public Response createProject(@Valid projectCreateRequestDTO requestDTO) {
        projectResponseDTO reponse= projectService.createProject(requestDTO);
        return Response.status(Response.Status.CREATED).entity(reponse).build();
    }

//    @PUT
//    @Path("/{id}")
//    public Response update(@PathParam("id") UUID id, @Valid ProjectUpdateRequestDTO dto) {
//        UUID updatedBy = UUID.fromString(jwt.getSubject());
//        return Response.ok(projectService.update(id, dto, updatedBy)).build();
//    }
//
//    @POST
//    @Path("/{id}/archive")
//    public Response archive(@PathParam("id") UUID id) {
//        UUID archivedBy = UUID.fromString(jwt.getSubject());
//        projectService.archive(id, archivedBy);
//        return Response.noContent().build();
//    }
//
//    @DELETE
//    @Path("/{id}")
//    public Response delete(@PathParam("id") UUID id) {
//        projectService.delete(id);
//        return Response.noContent().build();
//    }

///////////////////////////////PROJECT STATUS SERVICE ////////////////////////////
@GET
@RolesAllowed("admin")
@Path("/status")
@Tag(name ="Estados de proyecto " ,description = "")
public Response listActive() {
    List<projectStatusResponseDTO> statuses = projectService.listActive();
    return Response.ok(statuses).build();
}

}