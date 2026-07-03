package infrastructure.repository;

import domain.entity.userAvatar;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

import java.util.Optional;
import java.util.UUID;

public class userRepository implements PanacheRepositoryBase<userAvatar, UUID> {


    public Optional<userAvatar> findByUserId(String userId) {
        return find("userId", userId).firstResultOptional();
    }

    public Optional<userAvatar> findByObjectKey(String objectKey) {
        return find("objectKey", objectKey).firstResultOptional();
    }

    public void deleteByUserId(String userId) {
        delete("userId", userId);
    }
}
