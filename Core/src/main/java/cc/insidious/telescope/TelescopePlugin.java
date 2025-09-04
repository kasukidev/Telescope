package cc.insidious.telescope;

import cc.insidious.telescope.api.TelescopeAPI;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.profile.task.SaveRunnable;
import cc.insidious.telescope.registration.data.ConfigRegistrationHandler;
import cc.insidious.telescope.registration.data.ModuleRegistrationHandler;
import cc.insidious.telescope.registration.gameplay.CommandRegistrationHandler;
import cc.insidious.telescope.registration.gameplay.ListenerRegistrationHandler;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;
import java.util.stream.Stream;

@Getter
public class TelescopePlugin extends JavaPlugin {

    private TelescopeAPI telescopeAPI;
    private final HashMap<UUID, Long> activePlayers = new HashMap<>();


    @Override
    public void onEnable() {
        new ConfigRegistrationHandler(this).registerObjects();
        this.telescopeAPI = new TelescopeAPI();


        Stream.of(new ModuleRegistrationHandler(this, this.telescopeAPI),
                        new CommandRegistrationHandler(this),
                        new ListenerRegistrationHandler(this))
                .forEachOrdered(IRegistrationHandler::registerObjects);

        new SaveRunnable(this).run();
    }

    public void onDisable() {
        this.savePlaytime();
        this.telescopeAPI.shutdown();
    }

    private void savePlaytime() {
        IProfileHandler profileHandler = this.getTelescopeAPI().get(IProfileHandler.class);

        List<UUID> toRemove = new ArrayList<>();

        activePlayers.forEach((uuid, startTime) ->
                profileHandler.getFromCache(uuid).ifPresent(profile -> {
                    long total = (System.currentTimeMillis() - startTime) / 1000;

                    ProfileWrapper updated = profile.setPlaytime(profile.getPlaytime() + total)
                            .setLastSeen(System.currentTimeMillis())
                            .setChanged(true);

                    profileHandler.addToCache(updated);
                    toRemove.add(uuid);
                })
        );

        toRemove.forEach(activePlayers::remove);
    }

}
