package application.service;

import api.resource.dto.request.tagDTO;
import domain.entity.projectEntity;
import domain.entity.tagEntity;
import infrastructure.repository.projectRepository;
import infrastructure.repository.tagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
public class tagService {

    @Inject
    tagRepository tagRepository;

    @Inject
    projectRepository projectRepository;

    public List<tagDTO> findByProject(UUID projectId) {
        return tagRepository.findActiveByProject(projectId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public tagDTO findById(UUID id) {
        tagEntity tag = tagRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Tag not found: " + id));
        return toDTO(tag);
    }

    @Transactional
    public tagDTO create(UUID projectId, String name, String colorHex) {
        projectEntity project = projectRepository.findByIdOptional(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));

        if (tagRepository.findByProjectAndName(projectId, name).isPresent()) {
            throw new IllegalArgumentException("Tag name already exists in this project");
        }

        tagEntity tag = new tagEntity();
        tag.setProject(project);
        tag.setName(name);
        tag.setColorHex(colorHex);
        tag.setActive(true);
        tag.setCreatedAt(LocalDateTime.now());

        tagRepository.persist(tag);
        return toDTO(tag);
    }

    @Transactional
    public tagDTO update(UUID id, String name, String colorHex, Boolean isActive) {
        tagEntity tag = tagRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Tag not found: " + id));

        if (name != null) tag.setName(name);
        if (colorHex != null) tag.setColorHex(colorHex);
        if (isActive != null) tag.setActive(isActive);

        tagRepository.persist(tag);
        return toDTO(tag);
    }

    @Transactional
    public void softDelete(UUID id) {
        tagEntity tag = tagRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Tag not found: " + id));
        tag.setActive(false);
        tagRepository.persist(tag);
    }

    private tagDTO toDTO(tagEntity e) {
        return new tagDTO(
                e.getTagId(),
                e.getProject() != null ? e.getProject().getProjectId() : null,
                e.getName(),
                e.getColorHex(),
                e.getActive(),
                e.getCreatedAt()
        );
    }
}