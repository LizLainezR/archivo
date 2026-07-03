package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(name = "project_statuses")
public class projectStatusEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "project_status_id", nullable = false)
    private UUID projectStatusId;

    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "display_name", nullable = false, length = 50)
    private String displayName;

    @Column(name = "allow_task_creation", nullable = false)
    private Boolean allowTaskCreation = true;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;
    @OneToMany(mappedBy = "projectStatus", fetch = FetchType.LAZY)


    private List<projectEntity> projects;
    public UUID getProjectStatusId() {
        return projectStatusId;
    }

    public void setProjectStatusId(UUID projectStatusId) {
        this.projectStatusId = projectStatusId;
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

    public Boolean getAllowTaskCreation() {
        return allowTaskCreation;
    }

    public void setAllowTaskCreation(Boolean allowTaskCreation) {
        this.allowTaskCreation = allowTaskCreation;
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

    public List<projectEntity> getProjects() {
        return projects;
    }

    public void setProjects(List<projectEntity> projects) {
        this.projects = projects;
    }
}
