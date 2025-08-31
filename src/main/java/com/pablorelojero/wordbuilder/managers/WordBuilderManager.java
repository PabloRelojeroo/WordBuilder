package com.pablorelojero.wordbuilder.managers;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

import java.util.HashMap;
import java.util.Map;

public class WordBuilderManager {

    public enum BuildMode {
        VERTICAL, HORIZONTAL
    }

    private final JavaPlugin plugin;
    private final Map<Character, Material> blockMappings;
    private final Map<Player, BuildMode> playerModes;
    private final int blockSpacing;
    private final int constructionDelay;

    public WordBuilderManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.blockMappings = new HashMap<>();
        this.playerModes = new HashMap<>();
        this.blockSpacing = plugin.getConfig().getInt("block_spacing", 0);
        this.constructionDelay = plugin.getConfig().getInt("construction_delay", 5);

        loadBlockMappings();
    }

    private void loadBlockMappings() {
        var config = plugin.getConfig().getConfigurationSection("block_mappings");
        if (config != null) {
            for (String key : config.getKeys(false)) {
                char letter = key.charAt(0);
                String materialName = config.getString(key);
                try {
                    Material material = Material.valueOf(materialName);
                    blockMappings.put(Character.toUpperCase(letter), material);
                } catch (IllegalArgumentException e) {
                    plugin.getLogger().warning("Material inválido para letra " + letter + ": " + materialName);
                    blockMappings.put(Character.toUpperCase(letter), Material.STONE);
                }
            }
        }
    }

    public void setBuildMode(Player player, BuildMode mode) {
        playerModes.put(player, mode);
    }

    public BuildMode getBuildMode(Player player) {
        return playerModes.getOrDefault(player, BuildMode.HORIZONTAL);
    }

    public void buildWord(Player player, String word) {
        if (word.isEmpty()) {
            player.sendMessage(ChatColor.RED + "La palabra no puede estar vacía");
            return;
        }

        String filteredWord = word.toUpperCase().replaceAll("[^A-Z]", "");
        if (filteredWord.isEmpty()) {
            player.sendMessage(ChatColor.RED + "La palabra debe contener al menos una letra");
            return;
        }

        Location startLocation = player.getLocation().clone();
        BuildMode mode = getBuildMode(player);

        player.sendMessage(ChatColor.GREEN + "Construyendo: " + filteredWord + " (Modo: " + mode + ")");

        for (int i = 0; i < filteredWord.length(); i++) {
            char letter = filteredWord.charAt(i);
            buildSingleLetter(startLocation, letter, i, mode, filteredWord.length());
        }

        if (mode == BuildMode.VERTICAL) {
            int elevationHeight = filteredWord.length() + 2;
            Location elevatedLocation = startLocation.clone().add(0, elevationHeight, 0);
            player.teleport(elevatedLocation);
        }
    }

    private void buildSingleLetter(Location startLocation, char letter, int position, BuildMode mode, int wordLength) {
        Material blockMaterial = blockMappings.getOrDefault(letter, Material.STONE);
        Location blockLocation = calculateBlockPosition(startLocation, position, mode, wordLength);

        blockLocation.getBlock().setType(blockMaterial);
    }

    private Location calculateBlockPosition(Location start, int position, BuildMode mode, int wordLength) {
        Location blockLocation = start.clone();

        switch (mode) {
            case VERTICAL:
                // Cambio aquí: restar la posición desde la longitud de la palabra para invertir el orden
                blockLocation.add(0, wordLength - 1 - position, 0);
                break;
            case HORIZONTAL:
                blockLocation.add(0, 0, position);
                break;
        }

        return blockLocation;
    }

    public Material getBlockForLetter(char letter) {
        return blockMappings.getOrDefault(Character.toUpperCase(letter), Material.STONE);
    }

    public void setBlockForLetter(char letter, Material material) {
        blockMappings.put(Character.toUpperCase(letter), material);
        plugin.getConfig().set("block_mappings." + Character.toUpperCase(letter), material.name());
        plugin.saveConfig();
    }
}