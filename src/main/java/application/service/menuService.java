package application.service;

import api.resource.dto.menuDTO;
import domain.entity.menuItemEntity;
import infrastructure.repository.menuItemRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped

public class menuService {
    @Inject
    menuItemRepository repositoryItemMenu;

    public List<menuDTO> getNavigationTree() {
        // Obtenemos todos los activos una sola vez (Optimización)
        List<menuItemEntity> allActive = repositoryItemMenu.findActiveMenus();

        return allActive.stream()
                .filter(m -> m.getParent() == null) // Raíces
                .map(root -> convertToDto(root, allActive))
                .toList();
    }

    private menuDTO convertToDto(menuItemEntity current, List<menuItemEntity> pool) {
        List<menuDTO> children = pool.stream()
                .filter(m -> m.getParent() != null && m.getParent().getId().equals(current.getId()))
                .map(child -> convertToDto(child, pool))
                .toList();

        return new menuDTO(current.getId(), current.getName(), current.getIcon(),
                current.getRoute(), current.getSortOrder(), children);
    }


    @Transactional
    public void sofDelete(UUID id){
        long registerUpdate = repositoryItemMenu.executeBulkSoftDelete(id);

        if(registerUpdate==0){
            throw new NotFoundException("No se encontró en menú para eliminar");
        }
    }



}