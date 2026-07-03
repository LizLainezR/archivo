package infrastructure.repository;

import domain.entity.taskChecklistItemEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class taskChecklistItemRepository implements PanacheRepositoryBase<taskChecklistItemEntity, UUID> {

    public List<taskChecklistItemEntity> findByTask(UUID taskId) {
        return list("task.taskId = ?1 order by sortOrder", taskId);
    }

    public List<taskChecklistItemEntity> findCompletedByTask(UUID taskId) {
        return list("task.taskId = ?1 and isCompleted = ?2", taskId, true);
    }

    public List<taskChecklistItemEntity> findPendingByTask(UUID taskId) {
        return list("task.taskId = ?1 and isCompleted = ?2", taskId, false);
    }

    public long countByTask(UUID taskId) {
        return count("task.taskId = ?1", taskId);
    }

    public long countCompletedByTask(UUID taskId) {
        return count("task.taskId = ?1 and isCompleted = ?2", taskId, true);
    }
}