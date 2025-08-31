package com.pablorelojero.wordbuilder.commands;

import com.pablorelojero.wordbuilder.managers.WordBuilderManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RespuestaCommand implements CommandExecutor {

    private final WordBuilderManager wordBuilderManager;

    public RespuestaCommand(WordBuilderManager wordBuilderManager) {
        this.wordBuilderManager = wordBuilderManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando solo puede ser usado por jugadores.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Uso: /respuesta <palabra>");
            return true;
        }

        Player player = (Player) sender;

        StringBuilder wordBuilder = new StringBuilder();
        for (String arg : args) {
            wordBuilder.append(arg);
        }
        String word = wordBuilder.toString();

        if (word.length() > 50) {
            player.sendMessage(ChatColor.RED + "La palabra es demasiado larga (máximo 50 caracteres).");
            return true;
        }

        wordBuilderManager.buildWord(player, word);
        return true;
    }
}