package infrastructure.repository;

import domain.entity.MenuItemEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class MenuItemRepository implements PanacheRepositoryBase<MenuItemEntity, UUID> {

   public List<MenuItemEntity> findActiveMenus() {
        return list("isActive=true", Sort.by("sortOrder")
        );
    }

    public long executeBulkSoftDelete(UUID targetId){
       return update("update MenuItemEntity m set m.isActive= false"+
               "where m.id= ?1 " +
               "or m.parent.id = ?1" +
               "or m.parent.id in (select sub.id from MenuItemEntity sub where sub.parent.id =?1 )", targetId);
    }
}
