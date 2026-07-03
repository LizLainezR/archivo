package api.resource.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record projectResponseDTO(
        UUID projectId,
        String code,
        String name,
        String description,
        String statusName,
        String statusCode,
        LocalDate startDate,
        LocalDate endDate,
        Boolean isArchived
)
{}