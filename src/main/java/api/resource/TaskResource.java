package api.resource;

import application.service.TaskService;
import domain.entity.StatusTaskEntity;
import domain.entity.TaskEntity;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.UpdateTimestamp;
import org.jboss.logging.Logger;

@Path("/api/v1/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TaskResource {
    private static final Logger LOG = Logger.getLogger(TaskResource.class);
    private final TaskService taskService;

    @Inject
    public TaskResource(TaskService taskService){
        this.taskService = taskService;
    }
    @GET
    public Response getAll() {
        return Response.ok(taskService.getAllTask()).build();
    }


    @GET
    @Path("/search")
    public Response searchByName(@QueryParam("nameTask") String nameTask){
        List<TaskEntity> tasks = taskService.searchNameTask(nameTask);
        return Response.ok(tasks).build();
    }



    @GET
    @Path("/StatusTask")
    public Response getAllStatusTask(){
        return Response.ok(taskService.getAllStatusTask()).build();
    }

    @POST
    @Path("/status")
     public Response createTask(@Valid StatusTaskEntity statusTaskEntity, @Context UriInfo UriInfo){
        LOG.debug("ENTRA AQUI");
       StatusTaskEntity createdStatus = taskService.createStatusTask(statusTaskEntity);

        URI uri = UriInfo.getAbsolutePathBuilder()
                .path(createdStatus.getStatusId().toString())
                .build();
        return Response.created(uri).entity(createdStatus).build();
    }

    @DELETE
    @Path("/statusbar")
    public Response deleteStatusTask(@QueryParam("statusTask_id") UUID statusTask_id){
  taskService.deleteStatusTask(statusTask_id);
        return Response.noContent().build();
    }


    @PUT
    @Path("/update-name")
    public Response updateName(@QueryParam("status_task_id") UUID status_task_id, @QueryParam("nameStatus") String nameStatus) {
          StatusTaskEntity updatedEntity = taskService.updateStatusName(status_task_id, nameStatus);

        return Response.ok(updatedEntity).build();
    }

}
