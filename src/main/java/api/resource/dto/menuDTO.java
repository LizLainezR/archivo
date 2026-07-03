package api.resource.dto;

import java.util.List;
import java.util.UUID;

public record MenuDTO (
    UUID id,
    String name,
    String icon,
    String route,
    Integer sortOrder,
    List<MenuDTO> submenus)
{}
