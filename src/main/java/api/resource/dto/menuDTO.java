package api.resource.dto;

import jakarta.validation.constraints.*;

import java.util.List;
import java.util.UUID;

public record menuDTO(
        @NotNull UUID id,
        @NotBlank String name,
        String icon,
        String route,
        Integer sortOrder,
        @NotNull List<menuDTO> submenus // Lista vacía mejor que null
) {}