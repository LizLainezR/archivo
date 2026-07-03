package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name = "priority_levels")
public class priorityLevelEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "priority_level_id", nullable = false)
    private UUID priorityLevelId;

    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "display_name", nullable = false, length = 50)
    private String displayName;

    @Column(name = "color_hex", nullable = false, length = 7)
    private String colorHex = "#6B7280";

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    /**
     * Relación inversa con taskEntity
     */
    @OneToMany(mappedBy = "priorityLevel", fetch = FetchType.LAZY)
    private List<taskEntity> tasks;

    public UUID getPriorityLevelId() {
        return priorityLevelId;
    }

    public void setPriorityLevelId(UUID priorityLevelId) {
        this.priorityLevelId = priorityLevelId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public List<taskEntity> getTasks() {
        return tasks;
    }

    public void setTasks(List<taskEntity> tasks) {
        this.tasks = tasks;
    }
}
