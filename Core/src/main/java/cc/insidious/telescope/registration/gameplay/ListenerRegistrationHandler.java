package cc.insidious.telescope.registration.gameplay;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.listener.TelescopeListener;
import cc.insidious.telescope.profile.listener.ProfileListener;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.Listener;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ListenerRegistrationHandler implements IRegistrationHandler {

    private final TelescopePlugin instance;

    @Override
    public void registerObjects() {
        PluginManager manager = this.instance.getServer().getPluginManager();
        Stream.of(new ProfileListener(this.instance), new TelescopeListener(this.instance))
                .filter(Listener.class::isInstance)
                .forEach(listener -> manager.registerEvents(listener, instance));
    }
}
