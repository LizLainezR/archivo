package api.resource;

import application.service.TaskService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/api/v1/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TaskResource {


    @Inject
    TaskService taskService;

    @GET
    public Response getAll() {
        return Response.ok(taskService.getAllTask()).build();
    }

}
