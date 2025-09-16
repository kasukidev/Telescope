package cc.insidious.telescope.commands;

import cc.insidious.atlas.api.AtlasAPI;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Optional;
import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import cc.insidious.telescope.config.LangConfig;
import cc.insidious.telescope.utilities.CC;
import cc.insidious.telescope.utilities.duration.DurationUtils;
import cc.insidious.telescope.utilities.number.NumberUtil;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

public class CommandSeen {
    private final TelescopePlugin instance;

    private final IProfileHandler profileHandler;
    private final cc.insidious.atlas.api.profile.IProfileHandler atlasProfileHandler;

    public CommandSeen(TelescopePlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
        this.atlasProfileHandler = AtlasAPI.getInstance().get(cc.insidious.atlas.api.profile.IProfileHandler.class);
    }

    @Command(label = "seen", aliases = {"eseen"})
    public void executeSeen(Player player, @Optional(value = "self") String target){
        if (target.equalsIgnoreCase(player.getName())) {
            sendSeen(player, player, player.getUniqueId());
            return;
        }

        Player online = Bukkit.getPlayerExact(target);
        if (online != null) {
            sendSeen(player, online, online.getUniqueId());
            return;
        }

        OfflinePlayer offline = Bukkit.getOfflinePlayer(target);
        sendSeen(player, offline, offline.getUniqueId());
    }

    private void sendSeen(Player requester, OfflinePlayer target, UUID uuid) {
        java.util.Optional<ProfileWrapper> profileWrapperOpt = profileHandler.getFromCache(uuid);
        if (!profileWrapperOpt.isPresent()) {
            requester.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cNo profile found! Try again later."));
            requester.playSound(requester.getLocation(), XSound.BLOCK_LAVA_POP.parseSound(), 1, 1);
            return;
        }

        ProfileWrapper profileWrapper = profileWrapperOpt.get();
        sendSeenInfo(requester, target, profileWrapper);
    }


    private void sendSeenInfo(Player player, OfflinePlayer target, ProfileWrapper wrapper) {
        String statusLine = target.isOnline() ? "&e" + target.getName() + " is currently online locally!"
                : target.getName() + " was last seen locally:&f " + DurationUtils.formatDate(wrapper.getLastSeen());

        String lastLoginDate = target.isOnline() ? DurationUtils.formatDate(instance.getActivePlayers().get(player.getUniqueId()))
                : DurationUtils.formatDate(wrapper.getLastSeen());

        java.util.Optional<cc.insidious.atlas.api.profile.wrapper.ProfileWrapper> atlasProfileWrapper = atlasProfileHandler.getFromCache(player.getUniqueId());
        if(!atlasProfileWrapper.isPresent()){
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cNo profile found! Try again later."));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.parseSound(), 1, 1);
            return;
        }

        List<String> seenMessage = Lists.newArrayList(
                "",
                "&e&l/seen " + target.getName(),
                "&e" + statusLine,
                "&eLast Known Server:&f " + LangConfig.SERVER_NAME,
                "&eLast Logged In:&f " + lastLoginDate,
                "&eFaction: &fUnspecified",
                "&eBalance: &f$" + NumberUtil.formatCost(atlasProfileWrapper.get().getBalance()),
                "&eUUID: &f" + target.getUniqueId(),
                ""
        );

        seenMessage.forEach(line -> player.sendMessage(CC.chat(line)));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.parseSound(), 1f, 1f);
    }
}
