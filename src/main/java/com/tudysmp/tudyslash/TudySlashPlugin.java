package com.tudysmp.tudyslash;

import com.tudysmp.tudyslash.listener.SlashFilterListener;
import com.tudysmp.tudyslash.service.MessageService;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class TudySlashPlugin extends JavaPlugin implements TabExecutor {

    private MessageService messageService;
    private volatile Set<String> allowedCommands = Set.of();

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.messageService = new MessageService(this);
        loadAllowedCommands();

        getServer().getPluginManager().registerEvents(new SlashFilterListener(this, messageService), this);

        PluginCommand cmd = getCommand("tudyslash");
        if (cmd != null) {
            cmd.setExecutor(this);
            cmd.setTabCompleter(this);
        }

                new com.tudysmp.tudyslash.util.UpdateChecker(this).checkAsync();
getComponentLogger().info(Component.text("TudySlash başarıyla yüklendi!", NamedTextColor.AQUA));
    }

    public void loadAllowedCommands() {
        Set<String> set = new HashSet<>();
        for (String raw : getConfig().getStringList("allowed-commands")) {
            if (raw != null && !raw.isBlank()) {
                String normalized = raw.trim().toLowerCase(Locale.ROOT);
                if (normalized.startsWith("/")) {
                    normalized = normalized.substring(1);
                }
                set.add(normalized);
            }
        }
        this.allowedCommands = Set.copyOf(set);
    }

    public Set<String> getAllowedCommands() {
        return allowedCommands;
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!sender.hasPermission("tudyslash.admin")) {
            messageService.send(sender, "no-permission");
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            messageService.reload();
            loadAllowedCommands();
            for (Player player : Bukkit.getOnlinePlayers()) {
                player.updateCommands();
            }
            messageService.send(sender, "reloaded");
            return true;
        }
        sender.sendMessage(messageService.parse("<aqua>Kullanım: <white>/tudyslash reload</white></aqua>"));
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (args.length == 1 && sender.hasPermission("tudyslash.admin")) {
            return "reload".startsWith(args[0].toLowerCase(Locale.ROOT)) ? List.of("reload") : List.of();
        }
        return List.of();
    }
}
