package application.service;

import api.resource.dto.MenuDTO;
import domain.entity.MenuItemEntity;
import infrastructure.repository.MenuItemRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class MenuService {
    @Inject
    MenuItemRepository repositoryItemMenu;

    public List<MenuDTO> getNavigationTree() {
        List<MenuItemEntity> pool = repositoryItemMenu.findActiveMenus();

        return pool.stream()
                .filter(m -> m.parent == null).
                map(root -> convertToDto(root, pool))
                .toList();
    }

    private MenuDTO convertToDto(MenuItemEntity current, List<MenuItemEntity> pool) {
        List<MenuDTO> submenus = pool.stream()
                .filter(m -> m.getParent() !=
                        null && m.getParent().getId().equals(current.id)
                ).map(child -> convertToDto(child, pool)).toList();

        return new MenuDTO(current.id, current.name, current.icon, current.route, current.sortOrder, submenus);
    }



    @Transactional
    public void sofDelete(UUID id){
        long registerUpdate = repositoryItemMenu.executeBulkSoftDelete(id);

        if(registerUpdate==0){
            throw new NotFoundException("No se encontró en menú para eliminar");
        }
    }



}