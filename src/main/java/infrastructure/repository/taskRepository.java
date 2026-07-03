package infrastructure.repository;

import domain.entity.taskEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class taskRepository implements PanacheRepositoryBase<taskEntity, UUID> {

    public List<taskEntity> findByProject(UUID projectId) {
        return list("project.projectId = ?1", projectId);
    }

    public List<taskEntity> findActiveByProject(UUID projectId) {
        return list("project.projectId = ?1 and archived = ?2", projectId, false);
    }

    public List<taskEntity> findByCategory(UUID categoryId) {
        return list("category.categoryId = ?1", categoryId);
    }

    public List<taskEntity> findByStatus(UUID statusId) {
        return list("statusTask.statusTaskId = ?1", statusId);
    }

    public List<taskEntity> findByPriority(UUID priorityId) {
        return list("priorityLevel.priorityLevelId = ?1", priorityId);
    }

    public List<taskEntity> findByAssignedTo(UUID userId) {
        return list("assignedTo = ?1 and archived = ?2", userId, false);
    }

    public List<taskEntity> findByRequiredRole(String role) {
        return list("requiredRole = ?1 and archived = ?2", role, false);
    }

    public List<taskEntity> findOverdue() {
        return list("dueDate < current_timestamp and archived = ?1 and completedAt is null", false);
    }

    public List<taskEntity> findByProjectAndStatus(UUID projectId, UUID statusId) {
        return list("project.projectId = ?1 and statusTask.statusTaskId = ?2", projectId, statusId);
    }

    public List<taskEntity> searchByTitle(UUID projectId, String title) {
        return list("project.projectId = ?1 and lower(title) like ?2 and archived = ?3",
                projectId, "%" + title.toLowerCase() + "%", false);
    }

    public List<taskEntity> findByTags(List<UUID> tagIds) {
        return find("select t from taskEntity t join t.taskTags tt where tt.tag.tagId in :tagIds and t.archived = false",
                Parameters.with("tagIds", tagIds)).list();
    }

    public Optional<taskEntity> findByIdActive(UUID taskId) {
        return find("taskId = ?1 and archived = ?2", taskId, false).firstResultOptional();
    }

    public long countByProject(UUID projectId) {
        return count("project.projectId = ?1", projectId);
    }

    public long countByStatus(UUID statusId) {
        return count("statusTask.statusTaskId = ?1 and archived = ?2", statusId, false);
    }

    public long countOverdue() {
        return count("dueDate < current_timestamp and archived = ?1 and completedAt is null", false);
    }

    public List<taskEntity> findRecent(int limit) {
        return find("order by createdAt desc").page(0, limit).list();
    }


    //FLEXIBLE SEARCH "I LIKE" FOR FIND HOMEWORKS, CONTAIN THAT PART OF NAME
//    public List<taskEntity> findByName(String titleName){
//        List<taskEntity> consulta = list("title ILIKE ?1", "%" + titleName + "%");
//        return consulta;
//    }

    //CREATE A TASK ENTITY
    public Optional<taskEntity> create( taskEntity entity){
        persist(entity);
        return Optional.of(entity);
    }

    // SEARCH OF NAME EXACT. USE WHEN UPDATE OR DELETE
    public Optional<taskEntity> findByTitleExact(String titleName){
        return find("title", titleName).firstResultOptional();
    }

    // VALIDATE, IF EXIST TITLE, RETURN A COUNT
    public boolean existsByTitle(String title){
        return count("title"+title) > 0;
    }


}