package application.service.mapper;

import api.resource.dto.response.projectResponseDTO;
import domain.entity.projectEntity;
import domain.entity.projectStatusEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class projectMapper {

    public projectResponseDTO toResponse(projectEntity entity) {

        projectStatusEntity status =
                entity.getProjectStatus();

        return new projectResponseDTO(

                entity.getProjectId(),

                entity.getCode(),

                entity.getName(),

                entity.getDescription(),

                status.getDisplayName(),

                status.getCode(),

                entity.getStartDate(),

                entity.getEndDate(),

                entity.getArchived()

        );
    }
}
