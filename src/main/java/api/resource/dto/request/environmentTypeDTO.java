package api.resource.dto;

import java.util.UUID;

public record environmentTypeDTO(
        UUID environmentTypeId,
        String code,
        String displayName,
        Boolean isActive
) {}