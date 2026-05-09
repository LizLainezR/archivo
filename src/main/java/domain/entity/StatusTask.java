package domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "status_tasks")
public class StatusTask {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "status_task_id")
     private Long statusId;

@OneToMany (mappedBy = "statusTask")
    private List<TaskEntity> taskEntity = new ArrayList<>();

}
