package infrastructure.repository;

import domain.entity.originTypeEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class originTypeRepository implements PanacheRepositoryBase<originTypeEntity, UUID> {

    public Optional<originTypeEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<originTypeEntity> findActive() {
        return list("isActive", true);
    }

    public List<originTypeEntity> findRequiringExternalId() {
        return list("requiresExternalId = ?1 and isActive = ?2", true, true);
    }
}