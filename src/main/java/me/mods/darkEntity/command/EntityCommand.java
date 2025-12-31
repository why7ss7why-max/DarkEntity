package me.mods.darkEntity.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import static ru.civworld.darkAPI.DarkAPI.parse;

public class EntityCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(!sender.hasPermission("darkentity.admin")){
            sender.sendMessage(parse("<prefix>Вы <red>не администратор<white>!"));
            return true;
        }

        sender.sendMessage(parse("<prefix>Плагин <green>успешно <white>работает!"));

        return true;
    }
}
