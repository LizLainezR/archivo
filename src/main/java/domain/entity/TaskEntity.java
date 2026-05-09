package domain.entity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity

@Table (name = "tasks")
public class TaskEntity {
@Id
@Column (name = "task_id")
@GeneratedValue (strategy = GenerationType.IDENTITY )
private Long taskId;

@Column(name = "title")
    private String title;
@Column (name = "description")
    private String description;
@Column (name = "status" )
    private boolean status;

@ManyToOne
   @JoinColumn (name = "status_task_id") private StatusTask statusTask ;


}
