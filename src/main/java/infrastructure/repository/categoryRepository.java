package infrastructure.repository;

import domain.entity.categoryEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class categoryRepository implements PanacheRepositoryBase<categoryEntity, UUID> {

    public List<categoryEntity> findByProject(UUID projectId) {
        return list("project.projectId = ?1", projectId);
    }

    public List<categoryEntity> findActiveByProject(UUID projectId) {
        return list("project.projectId = ?1 and isActive = ?2", projectId, true);
    }

    public List<categoryEntity> findRootCategoriesByProject(UUID projectId) {
        return list("project.projectId = ?1 and parentCategory is null and isActive = ?2", projectId, true);
    }

    public List<categoryEntity> findSubCategories(UUID parentId) {
        return list("parentCategory.categoryId = ?1 and isActive = ?2", parentId, true);
    }

    public Optional<categoryEntity> findByProjectAndName(UUID projectId, String name) {
        return find("project.projectId = ?1 and name = ?2", projectId, name).firstResultOptional();
    }
}