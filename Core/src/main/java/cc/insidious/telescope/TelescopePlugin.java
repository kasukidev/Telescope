package cc.insidious.telescope;

import cc.insidious.telescope.api.TelescopeAPI;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.profile.task.SaveRunnable;
import cc.insidious.telescope.registration.data.ConfigRegistrationHandler;
import cc.insidious.telescope.registration.data.ModuleRegistrationHandler;
import cc.insidious.telescope.registration.gameplay.CommandRegistrationHandler;
import cc.insidious.telescope.registration.gameplay.ListenerRegistrationHandler;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;
import java.util.stream.Stream;

@Getter
public class TelescopePlugin extends JavaPlugin {

    private TelescopeAPI telescopeAPI;
    private HashMap<UUID, Long> activePlayers = new HashMap<>();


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
        this.telescopeAPI.shutdown();
    }
}
