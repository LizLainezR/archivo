
package api.resource.dto;

import java.util.UUID;

public record originTypeDTO(
        UUID originTypeId,
        String code,
        String displayName,
        Boolean requiresExternalId,
        String idFormatRegex,
        Boolean isActive
) {}

