package infrastructure.repository;

import domain.entity.tagEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class tagRepository implements PanacheRepositoryBase<tagEntity, UUID> {

    public List<tagEntity> findByProject(UUID projectId) {
        return list("project.projectId = ?1", projectId);
    }

    public List<tagEntity> findActiveByProject(UUID projectId) {
        return list("project.projectId = ?1 and isActive = ?2", projectId, true);
    }

    public Optional<tagEntity> findByProjectAndName(UUID projectId, String name) {
        return find("project.projectId = ?1 and name = ?2", projectId, name).firstResultOptional();
    }

//    public List<tagEntity> findByIds(List<UUID> tagIds) {
//        return list("tagId in ?1", tagIds);
//    }
}