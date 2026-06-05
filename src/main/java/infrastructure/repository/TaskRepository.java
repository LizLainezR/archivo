package infrastructure.repository;

import domain.entity.TaskEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class TaskRepository implements PanacheRepositoryBase<TaskEntity, UUID> {


    //FLEXIBLE SEARCH "I LIKE" FOR FIND HOMEWORKS, CONTAIN THAT PART OF NAME
    public List<TaskEntity> findByName(String titleName){
        List<TaskEntity> consulta = list("title ILIKE ?1", "%" + titleName + "%");
        return consulta;
    }

    //CREATE A TASK ENTITY
    public Optional<TaskEntity> create( TaskEntity entity){
        persist(entity);
        return Optional.of(entity);
    }

   // SEARCH OF NAME EXACT. USE WHEN UPDATE OR DELETE
    public Optional<TaskEntity> findByTitleExact(String titleName){
        return find("title", titleName).firstResultOptional();
    }

    // VALIDATE, IF EXIST TITLE, RETURN A COUNT
    public boolean existsByTitle(String title){
        return count("title"+title) > 0;
    }



}
