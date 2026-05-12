package domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "status_tasks")
public class StatusTask {

    @Id
    @Column (name = "status_task_id")
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID status_task_id;

    @Column (name = "name_status")
    private String name_status;

    @Column (name = "is_active")
    private boolean is_active;

   @OneToMany (mappedBy = "statusTask")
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

   public void setName_status( String name_status){
       this.name_status= name_status;
   }
}
