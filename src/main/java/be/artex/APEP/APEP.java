package be.artex.APEP;

import org.bukkit.World;
import org.bukkit.plugin.java.JavaPlugin;

public class APEP extends JavaPlugin {
    public static JavaPlugin instance;
    public static PregenState pregenState;
    public static World pregenedWorld = null;

    @Override
    public void onEnable() {
        instance = this;
        pregenState = PregenState.NOT_STARTED;
    }
}
