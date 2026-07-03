package api.resource;

import application.service.taskService;
import domain.entity.statusTaskEntity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.UUID;

import org.jboss.logging.Logger;

@Path("/api/v1/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class taskResource {

    private static final Logger LOG = Logger.getLogger(taskResource.class);

    private final taskService taskService;

    //CALL SERVICE TASK ENTITY AND STATUS_TASK ENTITY
    @Inject
    public taskResource(taskService taskService){
        this.taskService = taskService;
    }


    @GET
    public Response getAll() {
        return Response.ok(taskService.getAllTask()).build();
    }


//    @GET
//    @Path("/{titleTask}")
//    public Response searchByName(@PathParam("titleTask") String titleTask){
//        List<taskEntity> tasks = taskService.searchNameTask(titleTask);
//        return Response.ok(tasks).build();
//    }


//--------------------------------------------STATUS TASK --------------------------------------------------------
    @GET
    @Path(" ")
    @RolesAllowed("admin")
    public Response getAllStatusTask(){
        return Response.ok(taskService.getAllStatusTask()).build();
    }

    @POST
    @Path("")
     public Response createTask(@Valid statusTaskEntity statusTaskEntity, @Context UriInfo UriInfo){
        LOG.debug("ENTRA AQUI");

       statusTaskEntity createdStatus = taskService.createStatusTask(statusTaskEntity);

        URI uri = UriInfo.getAbsolutePathBuilder()
                .path(createdStatus.getStatusTaskId().toString())
                .build();
        return Response.created(uri).entity(createdStatus).build();
    }

    @DELETE
    @Path("/{statusTask_id}")
    public Response deleteStatusTask(@PathParam("statusTask_id") UUID statusTask_id){
  taskService.deleteStatusTask(statusTask_id);
        return Response.noContent().build();
    }


    @PUT
    @Path("/{status_task_id}/name-status/{name_status}")
    public Response updateName(@PathParam("status_task_id") UUID status_task_id, @PathParam("name_status") String nameStatus) {
          statusTaskEntity updatedEntity = taskService.updateStatusName(status_task_id, nameStatus);

        return Response.ok(updatedEntity).build();
    }

}
