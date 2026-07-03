package api.resource.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;

public record tagDTO(
        UUID tagId,
        UUID projectId,
        String name,
        String colorHex,
        Boolean isActive,
        LocalDateTime createdAt
) {}