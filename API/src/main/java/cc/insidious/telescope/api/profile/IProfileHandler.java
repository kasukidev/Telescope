package cc.insidious.telescope.api.profile;

import cc.insidious.telescope.api.data.ILoadable;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

public interface IProfileHandler extends ILoadable {

    void addToCache(ProfileWrapper profileWrapper);

    void removeFromCache(UUID uniqueId);

    Optional<ProfileWrapper> getFromCache(UUID uniqueId);

    Collection<ProfileWrapper> getAllFromCache();

    void saveToDatabase(ProfileWrapper profileWrapper);

    void removeFromDatabase(UUID uniqueId);

    void saveAllToDatabase(Collection<ProfileWrapper> profileWrappers);

    void removeAllFromDatabase(Collection<UUID> uniqueIds);

    void getFromDatabase(UUID uniqueId, Consumer<Optional<ProfileWrapper>> consumer);

    void getAllFromDatabase(Consumer<Collection<ProfileWrapper>> consumer);
}