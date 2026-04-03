package net.strokkur.paper.cookbook.chattype;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Set;

public final class ChatTypeExample extends JavaPlugin {

  @Override
  public void onEnable() {
    final BroadcastManager broadcastManager = new BroadcastManager(getServer());

    getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
      event.registrar().register(broadcastManager.createCommand(), "Broadcast a message to the server", Set.of("bc"));
    });
  }
}
