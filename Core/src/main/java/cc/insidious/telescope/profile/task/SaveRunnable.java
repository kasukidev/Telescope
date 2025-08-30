package cc.insidious.telescope.profile.task;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.profile.util.ProfileSaveUtil;
import org.bukkit.scheduler.BukkitRunnable;

public class SaveRunnable extends BukkitRunnable {

    private final IProfileHandler profileHandler;

    public SaveRunnable(TelescopePlugin instance) {
        this.profileHandler = instance.getTelescopeAPI().get(IProfileHandler.class);
        long delay = 20 * 60L;
        this.runTaskTimer(instance, delay, delay);
    }

    @Override
    public void run() {
        this.saveProfiles();
    }

    private void saveProfiles() {
        if (profileHandler == null) {
            return;
        }
        ProfileSaveUtil.processProfileSaving(profileHandler);
    }

}