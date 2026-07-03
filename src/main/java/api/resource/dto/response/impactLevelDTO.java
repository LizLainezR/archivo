package api.resource.dto.reponse;

import java.util.UUID;

public record impactLevelDTO(
        UUID impactLevelId,
        String code,
        String displayName,
        Integer sortOrder,
        Boolean requiresApproval,
        Boolean isActive
) {}