package be.artex.APEP.command;

import be.artex.APEP.APEP;
import be.artex.APEP.PBiomeProvider;
import be.artex.APEP.PregenState;
import be.artex.APEP.populators.WaterFiller;
import be.artex.APEP.populators.WorldPopulator;
import net.kyori.adventure.text.Component;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PregenCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("You need to be an ingame player to execute this command!"));
            return true;
        }

        if (!checkState(player))
            return true;

        if (args.length == 0) {
            sender.sendMessage(Component.text("You must give a radius!\n /pregen <radius>"));
            return true;
        }

        if (parseRadius(player, args[0]) == -1)
            return false;

        APEP.pregenedWorld = new WorldCreator("pregened_world")
                .biomeProvider(new PBiomeProvider())
                .environment(World.Environment.NORMAL)
                .generateStructures(true)
                .createWorld();

        APEP.pregenedWorld.getPopulators().add(new WorldPopulator());

        return true;
    }

    public boolean checkState(Player sender) {
        if (APEP.pregenState == PregenState.IN_PROGRESS) {
            sender.sendMessage(Component.text("The pregen is already in progress."));
            return false;
        }

        if (APEP.pregenState == PregenState.FINISHED) {
            sender.sendMessage(Component.text("The pregen has already been done."));
            return false;
        }

        return true;
    }

    public int parseRadius(Player sender, String arg) {
        try {
            int radius = Integer.parseInt(arg);
            if (radius <= 0) {
                sender.sendMessage(Component.text("You must give a positive number!"));
                return -1;
            }

            return radius;
        } catch (NumberFormatException e) {
            sender.sendMessage(Component.text("You must give a number without any text!"));
            return -1;
        }
    }
}
