package infrastructure.repository;

import domain.entity.projectStatusEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class projectStatusRepository implements PanacheRepositoryBase<projectStatusEntity, UUID> {


    public Optional<projectStatusEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<projectStatusEntity> findAllActive() {
        return list("active", true);
    }

    public List<projectStatusEntity> findAllOrdered() {
        return listAllOrderedBySortOrder();
    }

    public List<projectStatusEntity> listAllOrderedBySortOrder() {
        return list("ORDER BY sortOrder ASC, displayName ASC");
    }
}