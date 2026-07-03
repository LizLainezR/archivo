package application.service.mapper;

import api.resource.dto.response.projectStatusResponseDTO;
import domain.entity.projectStatusEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class projectStatusMapper {


    public projectStatusResponseDTO toResponse(projectStatusEntity entity) {
        if (entity == null) {
            return null;
        }
        return new projectStatusResponseDTO(
                entity.getProjectStatusId(),
                entity.getCode(),
                entity.getDisplayName(),
                entity.getAllowTaskCreation(),
                entity.getActive(),
                entity.getSortOrder()
        );
    }
}
