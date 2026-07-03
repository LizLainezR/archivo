package infrastructure.repository;

import domain.entity.menuItemEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class menuItemRepository implements PanacheRepositoryBase<menuItemEntity, UUID> {

   public List<menuItemEntity> findActiveMenus() {
        return list("isActive=true", Sort.by("sortOrder")
        );
    }

    public long executeBulkSoftDelete(UUID targetId){
       return update("update menuItemEntity m set m.isActive= false"+
               "where m.id= ?1 " +
               "or m.parent.id = ?1" +
               "or m.parent.id in (select sub.id from menuItemEntity sub where sub.parent.id =?1 )", targetId);
    }
}
