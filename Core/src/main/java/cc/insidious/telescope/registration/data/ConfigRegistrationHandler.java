package cc.insidious.telescope.registration.data;

import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.config.LangConfig;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ConfigRegistrationHandler implements IRegistrationHandler {

    private final TelescopePlugin instance;

    private LangConfig langConfig;

    @Override
    public void registerObjects() {
        this.langConfig = new LangConfig(this.instance);
    }
}
