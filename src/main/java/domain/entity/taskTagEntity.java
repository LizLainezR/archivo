package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "task_tags",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"task_id", "tag_id"})
        }
)
public class taskTagEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "task_tag_id", nullable = false)
    private UUID taskTagId;

    // ==========================
    // RELACIÓN CON TASK
    // ==========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private taskEntity task;

    // ==========================
    // RELACIÓN CON TAG
    // ==========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id", nullable = false)
    private tagEntity tag;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public UUID getTaskTagId() {
        return taskTagId;
    }

    public void setTaskTagId(UUID taskTagId) {
        this.taskTagId = taskTagId;
    }

    public taskEntity getTask() {
        return task;
    }

    public void setTask(taskEntity task) {
        this.task = task;
    }

    public tagEntity getTag() {
        return tag;
    }

    public void setTag(tagEntity tag) {
        this.tag = tag;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
