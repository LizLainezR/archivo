package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "environment_types")
public class environmentTypeEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "environment_type_id", nullable = false)
    private UUID environmentTypeId;

    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "display_name", nullable = false, length = 50)
    private String displayName;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    // ==========================
    // RELACIÓN OPCIONAL (SI LO USAS EN PROJECTS O TASKS)
    // ==========================
//    @OneToMany(mappedBy = "environmentType", fetch = FetchType.LAZY)
//    private List<projectEntity> projects;

    public UUID getEnvironmentTypeId() {
        return environmentTypeId;
    }

    public void setEnvironmentTypeId(UUID environmentTypeId) {
        this.environmentTypeId = environmentTypeId;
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

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

}

