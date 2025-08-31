package com.pablorelojero.wordbuilder.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class TexturePackCommand implements CommandExecutor {

    private final JavaPlugin plugin;

    public TexturePackCommand(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("apply") && sender instanceof Player) {
            Player player = (Player) sender;
            applyTexturePack(player);
            return true;
        }

        showTexturePackInfo(sender);
        return true;
    }

    private void showTexturePackInfo(CommandSender sender) {
        String url = plugin.getConfig().getString("texture_pack.url");
        String sha1 = plugin.getConfig().getString("texture_pack.sha1");

        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "====== " + ChatColor.YELLOW + "TEXTURE PACK WORDBUILDER" + ChatColor.GOLD + " ======");
        sender.sendMessage("");
        sender.sendMessage(ChatColor.AQUA + "Para ver las letras correctamente necesitas el texture pack:");
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN + "Link de descarga:");
        sender.sendMessage(ChatColor.WHITE + url);
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN + "SHA1 Hash:");
        sender.sendMessage(ChatColor.GRAY + sha1);
        sender.sendMessage("");
        sender.sendMessage(ChatColor.YELLOW + "Instrucciones:");
        sender.sendMessage(ChatColor.WHITE + "1. Descarga el archivo ZIP del link");
        sender.sendMessage(ChatColor.WHITE + "2. Ve a Opciones > Paquetes de Recursos");
        sender.sendMessage(ChatColor.WHITE + "3. Arrastra el ZIP a la ventana");
        sender.sendMessage(ChatColor.WHITE + "4. Actívalo y ¡listo!");
        sender.sendMessage("");

        if (sender instanceof Player) {
            sender.sendMessage(ChatColor.LIGHT_PURPLE + "¿Quieres que se aplique automáticamente?");
            sender.sendMessage(ChatColor.LIGHT_PURPLE + "   Usa: " + ChatColor.WHITE + "/texturepack apply");
        }

        sender.sendMessage(ChatColor.GOLD + "=========================================");
    }

    private void applyTexturePack(Player player) {
        String url = plugin.getConfig().getString("texture_pack.url");
        String sha1 = plugin.getConfig().getString("texture_pack.sha1");

        if (url == null || sha1 == null) {
            player.sendMessage(ChatColor.RED + "Error: Configuración del texture pack no encontrada.");
            return;
        }

        try {
            byte[] sha1Hash = hexStringToByteArray(sha1);

            player.setResourcePack(url, sha1Hash);
            player.sendMessage(ChatColor.GREEN + "Texture pack enviado");
            player.sendMessage(ChatColor.YELLOW + "Acepta la descarga cuando aparezca el mensaje.");

            plugin.getLogger().info("Texture pack aplicado automáticamente a: " + player.getName());

        } catch (Exception e) {
            player.sendMessage(ChatColor.RED + "Error al aplicar el texture pack automáticamente.");
            player.sendMessage(ChatColor.GRAY + "Usa el link manual: /texturepack");
            plugin.getLogger().warning("Error aplicando texture pack a " + player.getName() + ": " + e.getMessage());
        }
    }


    private byte[] hexStringToByteArray(String hex) {
        hex = hex.replaceAll("\\s+", "").toLowerCase();

        int len = hex.length();
        byte[] data = new byte[len / 2];

        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        }

        return data;
    }
}