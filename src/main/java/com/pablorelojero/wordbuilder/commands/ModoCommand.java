package com.pablorelojero.wordbuilder.commands;

import com.pablorelojero.wordbuilder.managers.WordBuilderManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ModoCommand implements CommandExecutor {

    private final WordBuilderManager wordBuilderManager;

    public ModoCommand(WordBuilderManager wordBuilderManager) {
        this.wordBuilderManager = wordBuilderManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando solo puede ser usado por jugadores.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            WordBuilderManager.BuildMode currentMode = wordBuilderManager.getBuildMode(player);
            player.sendMessage(ChatColor.AQUA + "Modo actual: " + ChatColor.YELLOW + currentMode);
            player.sendMessage(ChatColor.GRAY + "Usa: /modo <vertical|horizontal>");
            return true;
        }

        String mode = args[0].toLowerCase();

        switch (mode) {
            case "vertical":
                wordBuilderManager.setBuildMode(player, WordBuilderManager.BuildMode.VERTICAL);
                player.sendMessage(ChatColor.GREEN + "Modo cambiado a " + ChatColor.BOLD + "VERTICAL");
                player.sendMessage(ChatColor.GRAY + "Las palabras se construirán hacia arriba y serás elevado.");
                break;
            case "horizontal":
                wordBuilderManager.setBuildMode(player, WordBuilderManager.BuildMode.HORIZONTAL);
                player.sendMessage(ChatColor.GREEN + "Modo cambiado a " + ChatColor.BOLD + "HORIZONTAL");
                player.sendMessage(ChatColor.GRAY + "Las palabras se construirán hacia adelante.");
                break;
            default:
                player.sendMessage(ChatColor.RED + "Modo inválido. Usa 'vertical' o 'horizontal'");
                player.sendMessage(ChatColor.GRAY + "Modo actual: " + wordBuilderManager.getBuildMode(player));
                break;
        }

        return true;
    }
}