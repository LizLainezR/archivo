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

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class TaskService {

   //Constructor
    private final TaskRepository taskRepository;
    private  final StatusTaskRepository statusTaskRepository;
   @Inject
    public TaskService(TaskRepository taskRepository, StatusTaskRepository statusTaskRepository) {
        this.taskRepository = taskRepository;
        this.statusTaskRepository= statusTaskRepository;
    }

    public List<TaskEntity> getAllTask(){
        return taskRepository.listAll();
    }

    public List<TaskEntity> searchNameTask(String nameTask){
       if(nameTask == null || nameTask.trim().length()>2){
           return  List.of();
       }
       String name_Task="%"+ nameTask+"%";
       return taskRepository.findByName(name_Task);
    }






   // SECCION  STATUS TASK
    @Transactional
    public StatusTaskEntity createStatusTask(StatusTaskEntity statusTaskEntity) {
       String NormalizeData= statusTaskEntity.getName_status().trim().toUpperCase();
       statusTaskEntity.setName_status(NormalizeData);
       if (statusTaskRepository.existsByStatusNameTask(NormalizeData)) {
           throw new BadRequestException("El estado  " + NormalizeData + "  ya se encuenta registrado");
       }

       statusTaskRepository.persist(statusTaskEntity);
       return statusTaskEntity;
    }

    @Transactional
    public List<StatusTaskEntity> getAllStatusTask(){
       return statusTaskRepository.listAll();
    }
    @Transactional
    public void deleteStatusTask(UUID statusTask_id){
          boolean deleted = statusTaskRepository.deleteById(statusTask_id);
          if(!deleted){
              throw new NotFoundException("el estado con el id "+ statusTask_id + " NO FUE ENCONTRADO" );
          }
    }
    @Transactional
    public StatusTaskEntity updateStatusName(UUID statusTask_id, String newName) {
        // Validation 1: Validar que el nombre no venga vacío
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("El nombre del estado no puede estar vacío.");
        }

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

        // Modificar SOLO el nombre
        entity.setName_status(newName);

        // En Panache, al estar en una sesión @Transactional, los cambios se guardan automáticamente al terminar el método
        return entity;
    }
}

