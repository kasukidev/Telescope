package cc.insidious.telescope.listener;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Optional;

public class TelescopeListener implements Listener {
    private final TelescopePlugin instance;
    private final IProfileHandler profileHandler;

    public TelescopeListener(TelescopePlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        instance.getActivePlayers().put(player.getUniqueId(), System.currentTimeMillis());

        if(this.profileHandler == null){
            return;
        }

        Optional<ProfileWrapper> profileWrapperOpt = this.profileHandler.getFromCache(player.getUniqueId());
        if(!profileWrapperOpt.isPresent()){
            return;
        }

        ProfileWrapper profileWrapper = profileWrapperOpt.get()
                .setLastSeen(System.currentTimeMillis())
                .setChanged(true);
        this.profileHandler.addToCache(profileWrapper);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event){
        Player player = event.getPlayer();
        long initialJoin = instance.getActivePlayers().get(player.getUniqueId());
        long totalStay = (System.currentTimeMillis() - initialJoin) / 1000;

        if(this.profileHandler == null){
            return;
        }

        Optional<ProfileWrapper> profileWrapperOpt = this.profileHandler.getFromCache(player.getUniqueId());
        if(!profileWrapperOpt.isPresent()){
            return;
        }

        ProfileWrapper profileWrapper = profileWrapperOpt.get();
        profileWrapper = profileWrapper
                .setPlaytime(profileWrapper.getPlaytime() + totalStay)
                .setChanged(true)
                .setLastSeen(System.currentTimeMillis());
        this.profileHandler.addToCache(profileWrapper);

        instance.getActivePlayers().remove(player.getUniqueId());
    }
}
