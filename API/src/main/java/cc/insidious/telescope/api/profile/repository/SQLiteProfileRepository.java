package cc.insidious.telescope.api.profile.repository;

import cc.insidious.telescope.api.constant.TelescopeConstant;
import cc.insidious.telescope.api.database.sqlite.AbstractSQLiteRepository;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class SQLiteProfileRepository extends AbstractSQLiteRepository<UUID> {
    public SQLiteProfileRepository(JavaPlugin instance) {
        super(instance, TelescopeConstant.SQLITE_DATABASE_NAME, TelescopeConstant.PROFILE_TABLE_NAME);
    }

    @Override
    public void close() throws Exception {

    }
}
