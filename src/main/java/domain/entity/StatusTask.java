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
     private UUID statusId;

@OneToMany (mappedBy = "statusTask")
    private List<TaskEntity> taskEntity = new ArrayList<>();
}
