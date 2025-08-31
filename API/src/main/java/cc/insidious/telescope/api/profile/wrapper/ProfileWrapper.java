package cc.insidious.telescope.api.profile.wrapper;

import cc.insidious.telescope.api.profile.ProfileOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor @Getter
public class ProfileWrapper {
    private final ProfileOuterClass.Profile profile;
    private boolean changed;

    public UUID getUniqueID(){
        try {
            return UUID.fromString(this.profile.getUniqueId());
        } catch (IllegalArgumentException e){
            e.printStackTrace();
            return null;
        }
    }

    public long getPlaytime(){
        return this.profile.getPlaytime();
    }
    public long getLastSeen(){
        return this.profile.getLastSeen();
    }

    public boolean hasChanged(){
        return this.changed;
    }

    public ProfileWrapper setPlaytime(long playtime){
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setPlaytime(playtime);
        return new ProfileWrapper(builder.build());
    }

    public ProfileWrapper setLastSeen(long time){
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setLastSeen(time);
        return new ProfileWrapper(builder.build());
    }

    public ProfileWrapper setChanged(boolean changed) {
        this.changed = changed;
        return this;
    }

    public static ProfileWrapper from(UUID uuid, long playtime){
        return new ProfileWrapper(ProfileOuterClass.Profile.newBuilder()
                .setUniqueId(uuid.toString())
                .setPlaytime(playtime)
                .build());
    }
}
