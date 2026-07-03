package api.resource.dto.request;

import java.util.UUID;

public record priorityLevelDTO(
        UUID priorityLevelId,
        String code,
        String displayName,
        String colorHex,
        Integer sortOrder,
        Boolean isActive
) {}