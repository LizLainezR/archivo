package application.service;

import api.resource.dto.response.impactLevelDTO;
import api.resource.dto.response.projectStatusResponseDTO;
import api.resource.dto.request.environmentTypeDTO;
import api.resource.dto.request.originTypeDTO;
import api.resource.dto.request.priorityLevelDTO;
import api.resource.dto.request.statusTaskDTO;
import domain.entity.*;
import infrastructure.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class catalogService {

    @Inject
    projectStatusRepository projectStatusRepository;

    @Inject
    statusTaskRepository statusTaskRepository;

    @Inject
    priorityLevelRepository priorityLevelRepository;

    @Inject
    impactLevelRepository impactLevelRepository;

    @Inject
    environmentTypeRepository environmentTypeRepository;

    @Inject
    originTypeRepository originTypeRepository;

    // ========== PROJECT STATUSES ==========
//    public List<projectStatusResponseDTO> getProjectStatuses() {
//        return projectStatusRepository.listActive().stream()
//                .map(this::toProjectStatusDTO)
//                .collect(Collectors.toList());
//    }

    private projectStatusResponseDTO toProjectStatusDTO(projectStatusEntity e) {
        return new projectStatusResponseDTO(
                e.getProjectStatusId(),
                e.getCode(),
                e.getDisplayName(),
                e.getAllowTaskCreation(),
                e.getActive(),
                e.getSortOrder()
        );
    }

    // ========== STATUS TASKS ==========
    public List<statusTaskDTO> getStatusTasks() {
        return statusTaskRepository.findActive().stream()
                .map(this::toStatusTaskDTO)
                .collect(Collectors.toList());
    }

    public List<statusTaskDTO> getNonTerminalStatusTasks() {
        return statusTaskRepository.findNonTerminal().stream()
                .map(this::toStatusTaskDTO)
                .collect(Collectors.toList());
    }

    private statusTaskDTO toStatusTaskDTO(statusTaskEntity e) {
        return new statusTaskDTO(
                e.getStatusTaskId(),
                e.getCode(),
                e.getNameStatus(),
                e.getDescription(),
                e.getSortOrder(),
                e.getTerminal(),
                e.getActive(),
                e.getCreatedAt()
        );
    }

    // ========== PRIORITY LEVELS ==========
    public List<priorityLevelDTO> getPriorityLevels() {
        return priorityLevelRepository.findAllOrdered().stream()
                .map(this::toPriorityLevelDTO)
                .collect(Collectors.toList());
    }

    private priorityLevelDTO toPriorityLevelDTO(priorityLevelEntity e) {
        return new priorityLevelDTO(
                e.getPriorityLevelId(),
                e.getCode(),
                e.getDisplayName(),
                e.getColorHex(),
                e.getSortOrder(),
                e.getActive()
        );
    }

    // ========== IMPACT LEVELS ==========
    public List<impactLevelDTO> getImpactLevels() {
        return impactLevelRepository.findActive().stream()
                .map(this::toImpactLevelDTO)
                .collect(Collectors.toList());
    }

    private impactLevelDTO toImpactLevelDTO(impactLevelEntity e) {
        return new impactLevelDTO(
                e.getImpactLevelId(),
                e.getCode(),
                e.getDisplayName(),
                e.getSortOrder(),
                e.getRequiresApproval(),
                e.getActive()
        );
    }

    // ========== ENVIRONMENT TYPES ==========
    public List<environmentTypeDTO> getEnvironmentTypes() {
        return environmentTypeRepository.findActive().stream()
                .map(this::toEnvironmentTypeDTO)
                .collect(Collectors.toList());
    }

    private environmentTypeDTO toEnvironmentTypeDTO(environmentTypeEntity e) {
        return new environmentTypeDTO(
                e.getEnvironmentTypeId(),
                e.getCode(),
                e.getDisplayName(),
                e.getActive()
        );
    }

    // ========== ORIGIN TYPES ==========
    public List<originTypeDTO> getOriginTypes() {
        return originTypeRepository.findActive().stream()
                .map(this::toOriginTypeDTO)
                .collect(Collectors.toList());
    }

    private originTypeDTO toOriginTypeDTO(originTypeEntity e) {
        return new originTypeDTO(
                e.getOriginTypeId(),
                e.getCode(),
                e.getDisplayName(),
                e.getRequiresExternalId(),
                e.getIdFormatRegex(),
                e.getActive()
        );
    }
}