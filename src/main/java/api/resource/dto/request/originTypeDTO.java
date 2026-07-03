
package api.resource.dto.request;

import java.util.UUID;

public record originTypeDTO(
        UUID originTypeId,
        String code,
        String displayName,
        Boolean requiresExternalId,
        String idFormatRegex,
        Boolean isActive
) {}

