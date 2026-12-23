package com.tudysmp.tudyslash.listener;

import com.tudysmp.tudyslash.TudySlashPlugin;
import com.tudysmp.tudyslash.service.MessageService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerCommandSendEvent;

import java.util.Locale;
import java.util.Set;

public final class SlashFilterListener implements Listener {

    private final TudySlashPlugin plugin;
    private final MessageService messageService;

    public SlashFilterListener(TudySlashPlugin plugin, MessageService messageService) {
        this.plugin = plugin;
        this.messageService = messageService;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCommandSend(PlayerCommandSendEvent event) {
        Player player = event.getPlayer();
        if (hasBypass(player)) {
            return;
        }

        Set<String> allowed = plugin.getAllowedCommands();
        event.getCommands().removeIf(cmd -> !allowed.contains(cmd.toLowerCase(Locale.ROOT)));
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onCommandPreprocess(PlayerCommandPreprocessEvent event) {
        if (!plugin.getConfig().getBoolean("block-unlisted-commands", true)) {
            return;
        }

        Player player = event.getPlayer();
        if (hasBypass(player)) {
            return;
        }

        String raw = event.getMessage().trim();
        if (!raw.startsWith("/")) {
            return;
        }

        String label = raw.substring(1).split("\\s+", 2)[0].toLowerCase(Locale.ROOT);
        if (!plugin.getAllowedCommands().contains(label)) {
            event.setCancelled(true);
            messageService.send(player, "command-blocked");
        }
    }

    private boolean hasBypass(Player player) {
        String perm = plugin.getConfig().getString("bypass-permission", "tudyslash.bypass");
        return player.isOp() || (perm != null && !perm.isBlank() && player.hasPermission(perm));
    }
}
