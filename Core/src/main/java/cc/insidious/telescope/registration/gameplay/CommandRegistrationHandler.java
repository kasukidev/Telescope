package cc.insidious.telescope.registration.gameplay;

import cc.insidious.fethmusmioma.CommandHandler;
import cc.insidious.telescope.TelescopePlugin;
import cc.insidious.telescope.api.registration.IRegistrationHandler;
import cc.insidious.telescope.commands.CommandPlaytime;
import cc.insidious.telescope.commands.CommandSeen;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class CommandRegistrationHandler implements IRegistrationHandler {

    private final TelescopePlugin instance;

    @Override
    public void registerObjects() {
        CommandHandler commandHandler = new CommandHandler(this.instance, "telescope");

        Stream.of(new CommandPlaytime(this.instance), new CommandSeen(this.instance))
                .forEachOrdered(commandHandler::registerCommand);
    }
}
