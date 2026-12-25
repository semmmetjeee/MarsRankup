package me.semmmetje.marsrankup.rank;

import com.vexsoftware.votifier.model.VotifierEvent;
import me.semmmetje.marsrankup.MarsRankupPlugin;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class NuVotifierListener implements Listener {
    private final MarsRankupPlugin plugin;
    public NuVotifierListener(MarsRankupPlugin plugin) { this.plugin = plugin; }
    @EventHandler
    public void onVote(VotifierEvent event) {
        if (!plugin.getConfig().getBoolean("votes.enabled", true)) return;
        String username = event.getVote().getUsername();
        if (username == null || username.isBlank()) { plugin.getLogger().warning("NuVotifier delivered a vote without a player username."); return; }
        OfflinePlayer player = Bukkit.getOfflinePlayer(username.trim());
        plugin.playerData().addVote(player.getUniqueId());
        plugin.getLogger().info("Registered NuVotifier vote for " + username + ". Total: " + plugin.playerData().getVotes(player.getUniqueId()));
    }
}
