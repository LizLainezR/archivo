package infrastructure.repository;

import domain.entity.statusTaskEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class statusTaskRepository implements PanacheRepositoryBase<statusTaskEntity, UUID> {

    //SEARCH STATUS NAME, A UNIQUE REGISTER IN THE DATABASE
    public Optional<statusTaskEntity> findByTitleExact(String name_status) {
        if (name_status == null || name_status.isBlank()) {
           // return Optional.empty();
            throw new IllegalArgumentException("El nombre del estado no puede estar vacío.");
        }
        return find("name_status = ?1", name_status).firstResultOptional();
    }

    //IT IS USED TO CHECK IF A STATE ALREADY EXISTS IN THE DATABASE, USING ITS NAME, SIMPLY RETURNING TRUE OR FALSE
     public boolean existsByStatusNameTask(String name_status) {
        if (name_status == null || name_status.isBlank()) {
            return false;
        }
        return count("name_status = ?1", name_status) > 0;
    }

    public Optional<statusTaskEntity> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public List<statusTaskEntity> findActive() {
        return list("isActive", true);
    }

    public List<statusTaskEntity> findNonTerminal() {
        return list("isTerminal = ?1 and isActive = ?2", false, true);
    }

    public List<statusTaskEntity> findTerminal() {
        return list("isTerminal = ?1 and isActive = ?2", true, true);
    }
}
