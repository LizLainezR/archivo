package infrastructure.repository;

import domain.entity.projectEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class projectRepository implements PanacheRepositoryBase<projectEntity, UUID> {

    public boolean existsByCode(String code){
        return count("code", code) > 0;
    }

    public List<projectEntity> findActive() {
        return list("archived", false);
    }

    public List<projectEntity> findByStatus(UUID statusId) {
        return list("projectStatus.projectStatusId = ?1", statusId);
    }

    public List<projectEntity> findByCreator(UUID createdBy) {
        return list("createdBy", createdBy);
    }

    public List<projectEntity> searchByName(String name) {
        return list("lower(name) like ?1", "%" + name.toLowerCase() + "%");
    }

    public long countActive() {
        return count("archived", false);
    }
}