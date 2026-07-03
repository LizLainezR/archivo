package domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "status_tasks")
public class StatusTaskEntity {

    @Id
    @Column (name = "status_task_id")
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID status_task_id;

    @Column (name = "name_status", nullable = false)
    @NotBlank(message = "El nombre del estado es obligatorio")
    private String name_status;

    @Column (name = "is_active")
    private boolean is_active=true;

   @OneToMany (mappedBy = "statusTask", cascade = CascadeType.ALL)
    private List<TaskEntity> taskEntity = new ArrayList<>();


   public UUID getStatusId (){
       return this.status_task_id;
   }

   public void setStatusId(UUID status_task_id){
       this.status_task_id = status_task_id;
   }

   public String getName_status(){
       return this.name_status;
   }

   public void setName_status(String name_status){
       this.name_status= name_status;
   }
}
