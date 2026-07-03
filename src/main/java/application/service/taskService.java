package application.service;

import domain.entity.StatusTaskEntity;
import domain.entity.TaskEntity;
import infrastructure.repository.StatusTaskRepository;
import infrastructure.repository.TaskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class TaskService {

   //Construct
    private final TaskRepository taskRepository;

    private  final StatusTaskRepository statusTaskRepository;

    @Inject

    public TaskService(TaskRepository taskRepository, StatusTaskRepository statusTaskRepository) {
        //REPOSITORY TASKENTITY
        this.taskRepository = taskRepository;
        //REPOSITORY STATUSTASKENTITY
        this.statusTaskRepository= statusTaskRepository;
    }

    // LIST ALL TASK --GET
    public List<TaskEntity> getAllTask(){
        return taskRepository.listAll();
    }

    //LIST SEARCH NAME TASK  /GET
    public List<TaskEntity> searchNameTask(String titleTask){
        if(titleTask == null || titleTask.trim().length()<2)
           throw new WebApplicationException("El nombre de la tarea debe tener al menos 2 caracteres",
                   Response.Status.BAD_REQUEST);

       String title_Task="%"+ titleTask+"%";
       return taskRepository.findByName(title_Task);
    }






   // ---------------------------------SECTION STATUS TASK-----------------------------------------
    //CREATE NAME STATUS TASK - POST
    @Transactional
    public StatusTaskEntity createStatusTask(StatusTaskEntity statusTaskEntity) {
       String normalizeData= statusTaskEntity.getName_status().trim().toUpperCase();
       statusTaskEntity.setName_status(normalizeData);

       if (statusTaskRepository.existsByStatusNameTask(normalizeData)) {
           throw new BadRequestException("El estado  " + normalizeData + "  ya se encuenta registrado");
       }

       statusTaskRepository.persist(statusTaskEntity);
       return statusTaskEntity;
    }
    // LIST ALL STATUS TASK
    @Transactional
    public List<StatusTaskEntity> getAllStatusTask(){
        return statusTaskRepository.listAll();
    }

    // DELETE STATUS TASK
    @Transactional
    public void deleteStatusTask(UUID statusTask_id){
          boolean deleted = statusTaskRepository.deleteById(statusTask_id);
          if(!deleted){
              throw new NotFoundException("El estado con el id "+ statusTask_id + " NO FUE ENCONTRADO" );
          }
    }


    @Transactional
    public StatusTaskEntity updateStatusName(UUID statusTask_id, String newName) {
        // Validation 1: Validar que el nombre no venga vacío
        statusTaskRepository.findByTitleExact(newName);
        // Validation 2: Buscar si la entidad existe por ID
        StatusTaskEntity entity = statusTaskRepository.findById(statusTask_id);
        if (entity == null) {
            throw new IllegalArgumentException("No se encontró el estado con el ID proporcionado.");
        }
        // Validation 3: Si el nombre cambia, verificar que no exista ya otro con ese mismo nombre
        if (!entity.getName_status().equalsIgnoreCase(newName)) {
            if (statusTaskRepository.existsByStatusNameTask(newName)) {
                throw new IllegalArgumentException("Ya existe un estado con el nombre: " + newName);
            }
        }

        entity.setName_status(newName);
        return entity;
    }
}

