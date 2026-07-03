package application.service;

import domain.entity.statusTaskEntity;
import domain.entity.taskEntity;
import infrastructure.repository.statusTaskRepository;
import infrastructure.repository.taskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class taskService {

   //Construct
    private final taskRepository taskRepository;

    private  final statusTaskRepository statusTaskRepository;

    @Inject

    public taskService(taskRepository taskRepository, statusTaskRepository statusTaskRepository) {
        //REPOSITORY TASKENTITY
        this.taskRepository = taskRepository;
        //REPOSITORY STATUSTASKENTITY
        this.statusTaskRepository= statusTaskRepository;
    }

    // LIST ALL TASK --GET
    public List<taskEntity> getAllTask(){
        return taskRepository.listAll();
    }

    //LIST SEARCH NAME TASK  /GET
//    public List<taskEntity> searchNameTask(String titleTask){
//        if(titleTask == null || titleTask.trim().length()<2)
//           throw new WebApplicationException("El nombre de la tarea debe tener al menos 2 caracteres",
//                   Response.Status.BAD_REQUEST);
//
//       String title_Task="%"+ titleTask+"%";
//       return title_Task;
//
//    }






   // ---------------------------------SECTION STATUS TASK-----------------------------------------
    //CREATE NAME STATUS TASK - POST
    @Transactional
    public statusTaskEntity createStatusTask(statusTaskEntity statusTaskEntity) {
       String normalizeData= statusTaskEntity.getNameStatus().trim().toUpperCase();
       statusTaskEntity.setNameStatus(normalizeData);

       if (statusTaskRepository.existsByStatusNameTask(normalizeData)) {
           throw new BadRequestException("El estado  " + normalizeData + "  ya se encuenta registrado");
       }

       statusTaskRepository.persist(statusTaskEntity);
       return statusTaskEntity;
    }
    // LIST ALL STATUS TASK
    @Transactional
    public List<statusTaskEntity> getAllStatusTask(){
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
    public statusTaskEntity updateStatusName(UUID statusTask_id, String newName) {
        // Validation 1: Validar que el nombre no venga vacío
        statusTaskRepository.findByTitleExact(newName);
        // Validation 2: Buscar si la entidad existe por ID
        statusTaskEntity entity = statusTaskRepository.findById(statusTask_id);
        if (entity == null) {
            throw new IllegalArgumentException("No se encontró el estado con el ID proporcionado.");
        }
        // Validation 3: Si el nombre cambia, verificar que no exista ya otro con ese mismo nombre
        if (!entity.getNameStatus().equalsIgnoreCase(newName)) {
            if (statusTaskRepository.existsByStatusNameTask(newName)) {
                throw new IllegalArgumentException("Ya existe un estado con el nombre: " + newName);
            }
        }

        entity.setNameStatus(newName);
        return entity;
    }
}

