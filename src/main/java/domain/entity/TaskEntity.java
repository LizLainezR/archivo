package domain.entity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity

@Table (name = "tasks")
public class TaskEntity {
@Id
@Column (name = "task_id")
@GeneratedValue (strategy = GenerationType.UUID )
private UUID task_id;

@Column(name = "title")
    private String title;
@Column (name = "description")
    private String description;
@Column (name = "status" )
    private boolean status;

@ManyToOne
   @JoinColumn (name = "status_task_id") private StatusTask statusTask ;


}
