package be.artex.APEP.command;

import be.artex.APEP.APEP;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class JoinCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (APEP.pregenedWorld == null) {
            sender.sendMessage(Component.text("You must pregen a world before joining it."));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("You must be a player to join the world."));
            return true;
        }

        player.teleport(new Location(APEP.pregenedWorld, 0, 120, 0));

        return false;
    }
}
