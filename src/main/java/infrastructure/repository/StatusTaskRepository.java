package infrastructure.repository;

import domain.entity.StatusTaskEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.UUID;
@ApplicationScoped
public class StatusTaskRepository implements PanacheRepositoryBase<StatusTaskEntity, UUID> {

    public Optional<StatusTaskEntity> findByTitleExact(String name_status) {
        if (name_status == null || name_status.isBlank()) {
            return Optional.empty();
        }
        return find("name_status = ?1", name_status).firstResultOptional();
    }

    public boolean existsByStatusNameTask(String name_status) {
        if (name_status == null || name_status.isBlank()) {
            return false;
        }

        return count("name_status = ?1", name_status) > 0;
    }


}
