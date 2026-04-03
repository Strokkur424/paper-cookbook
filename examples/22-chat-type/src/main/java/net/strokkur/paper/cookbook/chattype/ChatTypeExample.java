package net.strokkur.paper.cookbook.chattype;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Set;

public final class ChatTypeExample extends JavaPlugin {

  @Override
  public void onEnable() {
    final BroadcastManager broadcastManager = new BroadcastManager(getServer());
    final StaffChatManager staffchatManager = new StaffChatManager(new StaffChatAudience(getServer(), "example.staff_chat"));

    getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
      event.registrar().register(broadcastManager.createCommand(), "Broadcast a message to the entire server", Set.of("bc"));
      event.registrar().register(staffchatManager.createCommand(), "Broadcast a staff message to staff members", Set.of("sc"));
    });
  }
}
