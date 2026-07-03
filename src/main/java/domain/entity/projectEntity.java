package domain.entity;

import jakarta.persistence.*;

import java.time.*;
import java.util.UUID;

@Entity
@Table(name = "projects")
public class projectEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "project_id", nullable = false)
    private UUID projectId;

    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "name", nullable = false, length = 120)
    private String name;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_status_id", nullable = false)
    private projectStatusEntity projectStatus;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "is_archived", nullable = false)
    private Boolean archived = false;

    @Column(name = "archived_at")
    private LocalDateTime archivedAt;

    @Column(name = "archived_by")
    private UUID archivedBy;

    @Column(name = "created_by", nullable = false)
    private UUID createdBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_by")
    private UUID updatedBy;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;


    public UUID getProjectId() {
        return projectId;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public projectStatusEntity getProjectStatus() {
        return projectStatus;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Boolean getArchived() {
        return archived;
    }

    public LocalDateTime getArchivedAt() {
        return archivedAt;
    }

    public UUID getCreatedBy() {
        return createdBy;
    }

    public UUID getUpdatedBy() {
        return updatedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public UUID getArchivedBy() {
        return archivedBy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }



    /////////////SETTERS/////////////////////

    protected void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    protected void setProjectStatus(projectStatusEntity projectStatus) {
        this.projectStatus = projectStatus;
    }

    protected void setProjectId(UUID projectId) {
        this.projectId = projectId;
    }

    protected void setName(String name) {
        this.name = name;
    }

    protected void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    protected void setCreatedBy(UUID createdBy) {
        this.createdBy = createdBy;
    }

    protected void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    protected void setCode(String code) {
        this.code = code;
    }

    protected void setArchivedBy(UUID archivedBy) {
        this.archivedBy = archivedBy;
    }

    protected void setArchivedAt(LocalDateTime archivedAt) {
        this.archivedAt = archivedAt;
    }

    protected void setArchived(Boolean archived) {
        this.archived = archived;
    }

    protected void setDescription(String description) {
        this.description = description;
    }

    protected void setUpdatedBy(UUID updatedBy) {
        this.updatedBy = updatedBy;
    }

    protected void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    // Dentro de tu clase ProjectEntity
    public static projectEntity create(String code,
                                       String name,
                                       String description,
                                       projectStatusEntity status,
                                       LocalDate startDate,
                                       LocalDate endDate,
                                       UUID createdBy) {
        projectEntity entity = new projectEntity();

        entity.setCode(code);
        entity.setName(name);
        entity.setDescription(description);
        entity.setProjectStatus(status);

        entity.setStartDate(startDate);
        entity.setEndDate(endDate);

        entity.setArchived(false);

        entity.setCreatedBy(createdBy);

        LocalDateTime now = LocalDateTime.now();
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        return entity;
    }

////////////////////////////

}