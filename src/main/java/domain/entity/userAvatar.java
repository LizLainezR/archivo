package domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

public class userEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;  // Keycloak subject UUID

    @Column(name = "s3_key", nullable = false, length = 255)
    private String s3Key;   // Key en el bucket S3

    @Column(name = "s3_url", nullable = false, length = 512)
    private String s3Url;   // URL completa para acceso

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 50)
    private String contentType;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    // Soft delete para mantener historial
    public void softDelete() {
        this.active = false;
        this.deletedAt = Instant.now();
    }

    // Getters y Setters
    public UUID getId() { return id; }
    protected void setId(UUID id) { this.id = id; }

    public String getUserId() { return userId; }
    protected void setUserId(String userId) { this.userId = userId; }

    public String getS3Key() { return s3Key; }
    protected void setS3Key(String s3Key) { this.s3Key = s3Key; }

    public String getS3Url() { return s3Url; }
    protected void setS3Url(String s3Url) { this.s3Url = s3Url; }

    public String getFileName() { return fileName; }
    protected void setFileName(String fileName) { this.fileName = fileName; }

    public String getContentType() { return contentType; }
    protected void setContentType(String contentType) { this.contentType = contentType; }

    public Long getFileSize() { return fileSize; }
    protected void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public Boolean getActive() { return active; }
    protected void setActive(Boolean active) { this.active = active; }

    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public Instant getDeletedAt() { return deletedAt; }
}
