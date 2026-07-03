package infrastructure.repository;

import domain.entity.taskHistoryEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class taskHistoryRepository implements PanacheRepositoryBase<taskHistoryEntity, UUID> {

    public List<taskHistoryEntity> findByTask(UUID taskId) {
        return list("task.taskId = ?1 order by changedAt desc", taskId);
    }

    public List<taskHistoryEntity> findByField(UUID taskId, String fieldName) {
        return list("task.taskId = ?1 and fieldName = ?2 order by changedAt desc", taskId, fieldName);
    }

    public List<taskHistoryEntity> findByUser(UUID changedBy) {
        return list("changedBy = ?1 order by changedAt desc", changedBy);
    }

    public List<taskHistoryEntity> findRecentByTask(UUID taskId, int limit) {
        return find("task.taskId = ?1 order by changedAt desc", taskId).page(0, limit).list();
    }
}