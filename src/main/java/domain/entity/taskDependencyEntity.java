package domain.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "task_dependencies",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"task_id", "depends_on_task_id"})
        }
)
public class taskDependencyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "dependency_id", nullable = false)
    private UUID dependencyId;

    // ==========================
    // TAREA PRINCIPAL
    // ==========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private taskEntity task;

    // ==========================
    // TAREA DE LA QUE DEPENDE
    // ==========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "depends_on_task_id", nullable = false)
    private taskEntity dependsOnTask;

    @Column(name = "dependency_type", nullable = false, length = 20)
    private String dependencyType = "blocks";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public UUID getDependencyId() {
        return dependencyId;
    }

    public void setDependencyId(UUID dependencyId) {
        this.dependencyId = dependencyId;
    }

    public taskEntity getTask() {
        return task;
    }

    public void setTask(taskEntity task) {
        this.task = task;
    }

    public taskEntity getDependsOnTask() {
        return dependsOnTask;
    }

    public void setDependsOnTask(taskEntity dependsOnTask) {
        this.dependsOnTask = dependsOnTask;
    }

    public String getDependencyType() {
        return dependencyType;
    }

    public void setDependencyType(String dependencyType) {
        this.dependencyType = dependencyType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
