package be.artex.APEP;

import be.artex.APEP.command.JoinCommand;
import be.artex.APEP.command.PregenCommand;
import be.artex.APEP.populators.WaterFiller;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldInitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class APEP extends JavaPlugin implements Listener {
    public static JavaPlugin instance;
    public static PregenState pregenState;
    public static World pregenedWorld = null;

    @Override
    public void onEnable() {
        instance = this;
        pregenState = PregenState.NOT_STARTED;

        getCommand("pregen").setExecutor(new PregenCommand());
        getCommand("join").setExecutor(new JoinCommand());
    }
}
