package infrastructure.repository;

import domain.entity.environmentTypeEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class environmentTypeRepository implements PanacheRepositoryBase<environmentTypeEntity, UUID> {

    public Optional<environmentTypeEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<environmentTypeEntity> findActive() {
        return list("isActive", true);
    }
}