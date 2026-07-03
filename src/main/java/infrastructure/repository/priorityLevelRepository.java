package infrastructure.repository;

import domain.entity.priorityLevelEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class priorityLevelRepository implements PanacheRepositoryBase<priorityLevelEntity, UUID> {

    public Optional<priorityLevelEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<priorityLevelEntity> findActive() {
        return list("isActive", true);
    }

    public List<priorityLevelEntity> findAllOrdered() {
        return listAll(Sort.by("sortOrder"));
    }
}