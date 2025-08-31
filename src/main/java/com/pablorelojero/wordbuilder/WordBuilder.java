package com.pablorelojero.wordbuilder;

import com.pablorelojero.wordbuilder.commands.RespuestaCommand;
import com.pablorelojero.wordbuilder.commands.ModoCommand;
import com.pablorelojero.wordbuilder.commands.TexturePackCommand;
import com.pablorelojero.wordbuilder.managers.WordBuilderManager;
import org.bukkit.plugin.java.JavaPlugin;

public class WordBuilder extends JavaPlugin {

    private WordBuilderManager wordBuilderManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        wordBuilderManager = new WordBuilderManager(this);

        getCommand("respuesta").setExecutor(new RespuestaCommand(wordBuilderManager));
        getCommand("modo").setExecutor(new ModoCommand(wordBuilderManager));
        getCommand("texturepack").setExecutor(new TexturePackCommand(this));

        getLogger().info("WordBuilder habilitado correctamente");
        getLogger().info("Usa /texturepack para obtener el pack de texturas necesario");
    }

    @Override
    public void onDisable() {
        getLogger().info("WordBuilder deshabilitado");
    }

    public WordBuilderManager getWordBuilderManager() {
        return wordBuilderManager;
    }
}