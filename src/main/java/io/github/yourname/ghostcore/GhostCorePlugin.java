package io.github.yourname.ghostcore;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public final class GhostCorePlugin extends JavaPlugin implements Listener {

    private final MiniMessage miniMessage = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("GhostCore enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("GhostCore disabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        String raw = getConfig().getString("welcome-message", "<gold>Welcome, <player>!</gold>");
        String formatted = raw.replace("<player>", event.getPlayer().getName());
        event.getPlayer().sendMessage(miniMessage.deserialize(formatted));
    }

    @Override
    public boolean onCommand(
        @NotNull CommandSender sender,
        @NotNull Command command,
        @NotNull String label,
        @NotNull String[] args
    ) {
        if (command.getName().equalsIgnoreCase("ping")) {
            String raw = getConfig().getString("ping-response", "<green>Pong! GhostCore is running.</green>");
            sender.sendMessage(miniMessage.deserialize(raw));
            return true;
        }
        return false;
    }
}
