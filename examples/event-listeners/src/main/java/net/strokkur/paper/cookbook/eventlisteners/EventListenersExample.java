package net.strokkur.paper.cookbook.eventlisteners;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

/// All classes, which **implement the [Listener] interface** may contain
/// event handlers. Event handler methods always have a (`@EventHandler`)[EventHandler]
/// annotation on them. You can read more information on the Paper docs:
/// - [Event Listeners](https://docs.papermc.io/paper/dev/event-listeners/)
///
/// You can make your plugin main class a [Listener], but you can also use
/// a different class. This file shows how you can use both.
///
/// Multiple event handlers can be contained inside the same [Listener] class.
public final class EventListenersExample extends JavaPlugin implements Listener {

  @Override
  public void onEnable() {
    // The plugin manager handles anything surrounding plugins. You can
    // also use it to register your event listeners.
    final PluginManager manager = getServer().getPluginManager();

    // Create an instance of your listener class.
    final OtherClassListener otherListener = new OtherClassListener();

    // Register your listener. The second parameter is your JavaPlugin instance, which,
    // since we are inside your JavaPlugin, is just `this`.
    manager.registerEvents(otherListener, this);

    // You can also register your JavaPlugin as a listener. For this, just pass
    // `this` for both parameters.
    manager.registerEvents(this, this);
  }

  /// Method called whenever a player joins the game.
  @EventHandler
  void onJoin(PlayerJoinEvent event) {
    final Player player = event.getPlayer();

    /// Some events have methods for setting some results, like here the join message
    event.joinMessage(MiniMessage.miniMessage().deserialize(
        "<light_purple><player></light_purple> has <green>joined</green> the game.",
        Placeholder.component("player", player.name())
    ));
  }

  /// Method called whenever a player leaves the game.
  @EventHandler
  void onQuit(PlayerQuitEvent event) {
    final Player player = event.getPlayer();

    event.quitMessage(MiniMessage.miniMessage().deserialize(
        "<light_purple><player></light_purple> has <red>left</red> the game.",
        Placeholder.component("player", player.name())
    ));
  }
}
