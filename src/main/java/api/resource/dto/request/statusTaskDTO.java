package api.resource.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;

public record statusTaskDTO(
        UUID statusTaskId,
        String code,
        String nameStatus,
        String description,
        Integer sortOrder,
        Boolean isTerminal,
        Boolean isActive,
        LocalDateTime createdAt
) {}