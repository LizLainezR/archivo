package api.resource.dto.response;

import java.util.UUID;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "DTO de respuesta para un estado de proyecto")
public record projectStatusResponseDTO(
        @Schema(description = "ID único del estado", example = "550e8400-e29b-41d4-a716-446655440000")
        UUID projectStatusId,

        @Schema(description = "Código único del estado", example = "ACTIVE")
        String code,

        @Schema(description = "Nombre visible del estado", example = "Activo")
        String displayName,

        @Schema(description = "Permite crear tareas en este estado", example = "true")
        Boolean allowTaskCreation,

        @Schema(description = "Indica si el estado está activo", example = "true")
        Boolean active,

        @Schema(description = "Orden de visualización", example = "1")
        Integer sortOrder
) {}