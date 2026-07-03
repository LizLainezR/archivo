package api.resource.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record taskResponseDTO(
        UUID taskId,
        String projectName,
        UUID projectId,
        String categoryName,
        UUID categoryId,
        String statusName,
        UUID statusId,
        String priorityName,
        String priorityColor,
        UUID priorityId,
        String title,
        String description,
        UUID assignedTo,
        String requiredRole,
        LocalDateTime startDate,
        LocalDateTime dueDate,
        LocalDateTime completedAt,
        Boolean archived,
        LocalDateTime archivedAt,
        UUID archivedBy,
        UUID createdBy,
        LocalDateTime createdAt,
        UUID updatedBy,
        LocalDateTime updatedAt,
        List<String> tagNames,
        Integer checklistTotal,
        Integer checklistCompleted
) {}