package api.resource.dto;

import jakarta.validation.constraints.*;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.LocalDate;
import java.util.UUID;


public record projectCreateRequestDTO(
        @NotBlank(message = "El código es obligatorio")
        @Pattern(regexp = "^[A-Z0-9-]{3,20}$", message = "El código debe ser alfanumérico, sin espacios y de 3 a 20 caracteres")
        @Schema(description = "Código único del proyecto", example = "PROJ-2026-001", required = true)
        String code,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
        @Schema(description = "Nombre del proyecto", example = "Migración a Quarkus 3", required = true)
        String name,

        @Size(max = 2000, message = "La descripción no debe exceder los 2000 caracteres")
        @Schema(description = "Descripción detallada del proyecto")
        String description,

        @NotNull(message = "El estado es obligatorio")
        String projectStatusCode,

        @NotNull(message = "La fecha de inicio es obligatoria")
        @FutureOrPresent(message = "La fecha de inicio no puede ser una fecha pasada")
        @Schema(description = "Fecha de inicio del proyecto", example = "2026-07-01")
        LocalDate startDate,

        @Schema(description = "Fecha de fin estimada")
        LocalDate endDate
) {}