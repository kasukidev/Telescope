package cc.insidious.telescope.profile.listener;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;

import java.util.UUID;

public class ProfileListener implements Listener {

    private final IProfileHandler profileHandler;


    public ProfileListener(TelescopePlugin instance) {
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
    }

    @EventHandler
    public void onAsyncPlayerLogin(AsyncPlayerPreLoginEvent event) {
        UUID uuid = event.getUniqueId();

        if (this.profileHandler.getFromCache(uuid).isPresent()) {
            return;
        }

        this.profileHandler.getFromDatabase(uuid, optional -> {
            if (optional.isPresent()) {
                this.profileHandler.addToCache(optional.get());
                return;
            }

            ProfileWrapper profileWrapper = ProfileWrapper.from(uuid, 0).setChanged(true);
            this.profileHandler.addToCache(profileWrapper);
        });
    }
}