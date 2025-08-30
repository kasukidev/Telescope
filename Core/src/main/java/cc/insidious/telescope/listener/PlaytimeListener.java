package cc.insidious.telescope.listener;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import cc.insidious.telescope.utilities.CC;
import cc.insidious.telescope.utilities.duration.DurationUtils;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Optional;

public class PlaytimeListener implements Listener {
    private final TelescopePlugin instance;
    private final IProfileHandler profileHandler;

    public PlaytimeListener(TelescopePlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        instance.getActivePlayers().put(player.getUniqueId(), System.currentTimeMillis());
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event){
        Player player = event.getPlayer();
        long initialJoin = instance.getActivePlayers().get(player.getUniqueId());
        long totalStay = (System.currentTimeMillis() - initialJoin) / 1000;
        System.out.println("Played for: " + DurationUtils.formatLargestUnit(totalStay));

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
                .setChanged(true);
        this.profileHandler.addToCache(profileWrapper);

        instance.getActivePlayers().remove(player.getUniqueId());
    }
}
