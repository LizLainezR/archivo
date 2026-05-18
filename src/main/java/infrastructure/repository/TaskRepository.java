package infrastructure.repository;

import domain.entity.TaskEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class TaskRepository implements PanacheRepositoryBase<TaskEntity, UUID> {


    //buqueda flexible Ilike para encontrar tareas que contengan parte del nombre
    public List<TaskEntity> findByName(String titleName){
        List<TaskEntity> consulta = list("title ILIKE ?1", "%" + titleName + "%");
        return consulta;
    }
     //
    public Optional<TaskEntity> create( TaskEntity entity){
        persist(entity);
        return Optional.of(entity);
    }

   // BUSQUEDA DE NOMBRE EXACTO. USA CUANDO UPDATE O DELETE
    public Optional<TaskEntity> findByTitleExact(String titleName){
        return find("title", titleName).firstResultOptional();
    }
      // vALIDACION,  SI EL ELEMENTO BUSQCADOO EXISTE
    public boolean existsByTitle(String title){
        return count("title"+title) > 0;
    }



}
