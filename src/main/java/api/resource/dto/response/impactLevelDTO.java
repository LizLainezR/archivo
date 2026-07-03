package api.resource.dto.response;

import java.util.UUID;

public record impactLevelDTO(
        UUID impactLevelId,
        String code,
        String displayName,
        Integer sortOrder,
        Boolean requiresApproval,
        Boolean isActive
) {}