package infrastructure.repository;

import domain.entity.impactLevelEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class impactLevelRepository implements PanacheRepositoryBase<impactLevelEntity, UUID> {

    public Optional<impactLevelEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<impactLevelEntity> findActive() {
        return list("isActive", true);
    }

    public List<impactLevelEntity> findRequiringApproval() {
        return list("requiresApproval = ?1 and isActive = ?2", true, true);
    }
}