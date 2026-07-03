package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Entity
@Table(
        name = "tags",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"project_id", "name"})
        }
)
public class tagEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "tag_id", nullable = false)
    private UUID tagId;

    // ==========================
    // RELACIÓN CON PROJECT
    // ==========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private projectEntity project;

    @Column(name = "name", nullable = false, length = 30)
    private String name;

    @Column(name = "color_hex", length = 7)
    private String colorHex = "#6B7280";

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ==========================
    // RELACIÓN (si luego conectas con taskEntity)
    // ==========================
    @OneToMany(mappedBy = "tag")
    private List<taskTagEntity> taskTags;

    public UUID getTagId() {
        return tagId;
    }

    public void setTagId(UUID tagId) {
        this.tagId = tagId;
    }

    public projectEntity getProject() {
        return project;
    }

    public void setProject(projectEntity project) {
        this.project = project;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<taskTagEntity> getTaskTags() {
        return taskTags;
    }

    public void setTaskTags(List<taskTagEntity> taskTags) {
        this.taskTags = taskTags;
    }
}
