package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "origin_types")
public class originTypeEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "origin_type_id", nullable = false)
    private UUID originTypeId;

    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "display_name", nullable = false, length = 60)
    private String displayName;

    @Column(name = "requires_external_id", nullable = false)
    private Boolean requiresExternalId = false;

    @Column(name = "id_format_regex", length = 100)
    private String idFormatRegex;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;
//
//    // ==========================
//    // RELACIÓN OPCIONAL (si lo conectas a taskEntity)
//    // ==========================
//    @OneToMany(mappedBy = "originType", fetch = FetchType.LAZY)
//    private List<taskEntity> tasks;


    public UUID getOriginTypeId() {
        return originTypeId;
    }

    public void setOriginTypeId(UUID originTypeId) {
        this.originTypeId = originTypeId;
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

    public Boolean getRequiresExternalId() {
        return requiresExternalId;
    }

    public void setRequiresExternalId(Boolean requiresExternalId) {
        this.requiresExternalId = requiresExternalId;
    }

    public String getIdFormatRegex() {
        return idFormatRegex;
    }

    public void setIdFormatRegex(String idFormatRegex) {
        this.idFormatRegex = idFormatRegex;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }


}
