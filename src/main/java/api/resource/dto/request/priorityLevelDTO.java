package api.resource.dto;

import java.util.UUID;

public record priorityLevelDTO(
        UUID priorityLevelId,
        String code,
        String displayName,
        String colorHex,
        Integer sortOrder,
        Boolean isActive
) {}