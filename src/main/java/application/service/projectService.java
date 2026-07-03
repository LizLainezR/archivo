package application.service;

import api.resource.dto.response.projectResponseDTO;
import api.resource.dto.response.projectStatusResponseDTO;
import api.resource.dto.request.projectCreateRequestDTO;
import application.service.mapper.projectMapper;
import application.service.mapper.projectStatusMapper;
import domain.entity.projectEntity;
import domain.entity.projectStatusEntity;
import infrastructure.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
public class projectService {

    @Inject
    projectRepository projectRepository;
    @Inject
    projectStatusMapper mapper;
    @Inject
    projectMapper projectMapper;
    @Inject
    projectStatusRepository projectStatusRepository;
    @Inject
    JsonWebToken jwt;

    @Transactional
    public projectResponseDTO createProject(@Valid projectCreateRequestDTO requestdto) {
           validateBusinessRules(requestdto);

        projectStatusEntity status = projectStatusRepository.findByCode(requestdto.projectStatusCode())
                        .orElseThrow(() -> new RuntimeException("Estado no existe"));

        UUID currentUser = UUID.fromString(jwt.getSubject());

        projectEntity entity = projectEntity.create(

                requestdto.code(),
                requestdto.name(),
                requestdto.description(),

                status,

                requestdto.startDate(),
                requestdto.endDate(),

                currentUser
        );

        projectRepository.persist(entity);

         return projectMapper.toResponse(entity);
    }

    private void validateBusinessRules(projectCreateRequestDTO requestDTO){
        if (projectRepository.existsByCode(requestDTO.code())) {
            throw new ClientErrorException(
                    "Ya existe un proyecto",
                    Response.Status.CONFLICT
            );
        }

            if(requestDTO.endDate()!=null &&
                    requestDTO.endDate().isBefore(requestDTO.startDate())){
                throw new BadRequestException(
                        "La fecha final no puede ser menor que la fecha inicial."
                );
            }
    }












    /////////////////PROJECT STATUS SERVICE////////////////////////

    /**
     * Lista todos los estados ordenados por sortOrder
     */
    public List<projectStatusResponseDTO> listAll() {
        return projectStatusRepository.listAllOrderedBySortOrder()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Lista solo los estados activos
     */
    public List<projectStatusResponseDTO> listActive() {
        return projectStatusRepository.findAllActive()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Busca un estado por su ID
     */
    public projectStatusResponseDTO findById(UUID id) {
        projectStatusEntity entity = projectStatusRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Estado de proyecto no encontrado: " + id));
        return mapper.toResponse(entity);
    }

    /**
     * Busca un estado por su código
     */
    public projectStatusResponseDTO findByCode(String code) {
        projectStatusEntity entity = projectStatusRepository.findByCode(code)
                .orElseThrow(() -> new NotFoundException("Estado de proyecto no encontrado con código: " + code));
        return mapper.toResponse(entity);
    }











}