package application.service;

import domain.entity.TaskEntity;
import infrastructure.repository.TaskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class TaskService {

   private final TaskRepository taskRepository;
   @Inject
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //constructor
    //metodos service que reciba como parametro un objeto entidad
    //data post
    public  TaskEntity save( TaskEntity taskEntity){
       return  this.taskRepository.persist(taskEntity);
    }


    public List<TaskEntity> getAllTask(){
        return taskRepository.listAll();
    }


}

