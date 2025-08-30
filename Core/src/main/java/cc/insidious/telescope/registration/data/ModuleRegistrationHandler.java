package cc.insidious.telescope.registration.data;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.TelescopeAPI;
import cc.insidious.telescope.api.profile.IProfileHandler;
import cc.insidious.telescope.api.profile.repository.SQLiteProfileRepository;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.profile.SQLiteProfileHandler;
import cc.insidious.telescope.utilities.pair.Pair;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ModuleRegistrationHandler implements IRegistrationHandler {

    private final TelescopePlugin instance;
    private final TelescopeAPI telescopeAPI;

    @Override
    public void registerObjects() {
        Stream.of(Pair.from(IProfileHandler.class, new SQLiteProfileHandler(this.instance)))
                .forEachOrdered(pair -> this.telescopeAPI.register(pair.getKey(), pair.getValue()));

    }
}
