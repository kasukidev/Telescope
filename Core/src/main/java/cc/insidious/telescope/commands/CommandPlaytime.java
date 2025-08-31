package cc.insidious.telescope.commands;

import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Optional;
import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.wrapper.ProfileWrapper;
import cc.insidious.telescope.config.LangConfig;
import cc.insidious.telescope.utilities.CC;
import cc.insidious.telescope.utilities.duration.DurationUtils;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class CommandPlaytime {

    private final TelescopePlugin instance;
    private final IProfileHandler profileHandler;

    public CommandPlaytime(TelescopePlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
    }

    @Command(label = "playtime", aliases = {"pt", "activity"})
    public void executePlaytime(Player player, @Optional("self") String input) {
        if (input.equalsIgnoreCase(player.getName())) {
            sendPlaytime(player, player, player.getUniqueId());
            return;
        }

        Player online = Bukkit.getPlayerExact(input);
        if (online != null) {
            sendPlaytime(player, online, online.getUniqueId());
            return;
        }

        OfflinePlayer offline = Bukkit.getOfflinePlayer(input);
        sendPlaytime(player, offline, offline.getUniqueId());
    }

    private void sendPlaytime(Player requester, OfflinePlayer target, UUID uuid) {
        java.util.Optional<ProfileWrapper> profileWrapperOpt = profileHandler.getFromCache(uuid);
        if (!profileWrapperOpt.isPresent()) {
            requester.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cNo playtime found! Try again later."));
            requester.playSound(requester.getLocation(), XSound.BLOCK_LAVA_POP.parseSound(), 1, 1);
            return;
        }

        ProfileWrapper profileWrapper = profileWrapperOpt.get();
        long total = profileWrapper.getPlaytime();

        if (target.isOnline()) {
            Long join = instance.getActivePlayers().get(uuid);
            if (join != null) {
                total += (System.currentTimeMillis() - join) / 1000;
            }
        }

        sendPlaytimeInfo(requester, target.getName(), total);
    }


    private void sendPlaytimeInfo(Player player, String name, long playtime) {
        List<String> playtimeMessage = Lists.newArrayList(
                "",
                "&b&l&n" + name + "'s Playtime",
                "",
                "&d&l" + LangConfig.SERVER_NAME + ":&f " + DurationUtils.formatLargestUnit(playtime),
                "&d&lCurrent Season:&f " + DurationUtils.formatLargestUnit(playtime),
                "",
                "&d&lTotal:&f " + DurationUtils.formatLargestUnit(playtime),
                ""
        );

        playtimeMessage.forEach(line -> player.sendMessage(CC.chat(line)));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.parseSound(), 1f, 1f);
    }
}
