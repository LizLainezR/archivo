package domain.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table (name = "tasks")


public class TaskEntity extends PanacheEntityBase {
    @Id
    @Column (name = "task_id", nullable = false)
    @GeneratedValue (strategy = GenerationType.UUID )
    private UUID task_id;
    @Column(name = "title")
    private String title;
    @Column (name = "description")
    private String description;
    @Column (name = "is_archived")
    private boolean is_archived;

    @ManyToOne
            @JoinColumn (name = "status_task_id") private StatusTaskEntity statusTask ;

    public UUID getTaskId(){
        return task_id;
    }

    public void setTaskId(UUID task_id) {
        this.task_id = task_id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription( String description){
        this.description= description;
    }

    public boolean is_Archived(){
        return is_archived;
    }

    public void setIs_archived(boolean archived){
        this.is_archived =archived;
    }

    public StatusTaskEntity getStatusTask(){
        return statusTask;
    }

    public void setStatusTask (StatusTaskEntity statusTask){
        this.statusTask =statusTask;
    }
}
