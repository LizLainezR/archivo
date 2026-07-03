package domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.util.UUID;


@Entity
@Table(name = "impact_levels")
public class impactLevelEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "impact_level_id", nullable = false)
    private UUID impactLevelId;

    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "display_name", nullable = false, length = 60)
    private String displayName;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;

    @Column(name = "requires_approval", nullable = false)
    private Boolean requiresApproval = false;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    /**
     * Relación inversa (si luego taskEntity usa impact_level_id)
     * opcional por ahora, depende de tu diseño final
     */
//    @OneToMany(mappedBy = "impactLevel", fetch = FetchType.LAZY)
//    private List<taskEntity> tasks;

    public UUID getImpactLevelId() {
        return impactLevelId;
    }

    public void setImpactLevelId(UUID impactLevelId) {
        this.impactLevelId = impactLevelId;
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


    public Boolean getRequiresApproval() {
        return requiresApproval;
    }

    public void setRequiresApproval(Boolean requiresApproval) {
        this.requiresApproval = requiresApproval;
    }
}
