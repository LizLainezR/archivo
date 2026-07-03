package api.resource.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record taskRequestDTO(

        @NotNull(message = "El proyecto es obligatorio")
        UUID projectId,

        @NotNull(message = "La categoría es obligatoria")
        UUID categoryId,

        @NotNull(message = "El estado es obligatorio")
        UUID statusTaskId,

        @NotNull(message = "La prioridad es obligatoria")
        UUID priorityLevelId,

        @NotBlank(message = "El título es obligatorio")
        @Size(max = 120, message = "El título no puede exceder 120 caracteres")
        String title,

        String description,

        String descriptionHtml,

        UUID assignedTo,

        @NotBlank(message = "El rol requerido es obligatorio")
        @Size(max = 50, message = "El rol no puede exceder 50 caracteres")
        String requiredRole,

        LocalDateTime startDate,

        LocalDateTime dueDate,

        List<UUID> tagIds
) {}