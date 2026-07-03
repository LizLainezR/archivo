package api.resource.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.LocalDate;
import java.util.UUID;

public record projectUpdateRequestDTO(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
        @Schema(description = "Nuevo nombre del proyecto", example = "Evolución de Arquitectura")
        String name,

        @Size(max = 2000, message = "La descripción no debe exceder 2000 caracteres")
        @Schema(description = "Descripción detallada del proyecto")
        String description,

        @Schema(description = "ID del nuevo estado si se desea cambiar", example = "uuid-de-estado")
        UUID projectStatusId,

        @Schema(description = "Nueva fecha de inicio planificada")
        java.time.LocalDate startDate,

        @Schema(description = "Nueva fecha de fin planificada")
        java.time.LocalDate endDate
) {}