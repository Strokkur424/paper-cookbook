package net.strokkur.paper.cookbook.chattype;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import org.bukkit.Server;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

class StaffChatAudience implements ForwardingAudience {
  private final Server server;
  private final String permission;

  public StaffChatAudience(Server server, String permission) {
    this.server = server;
    this.permission = permission;
  }

  @Override
  public Iterable<? extends Audience> audiences() {
    final Set<Audience> audiences = server.getOnlinePlayers().stream()
      .filter(player -> player.hasPermission(permission))
      .collect(Collectors.toCollection(HashSet::new));
    audiences.add(server.getConsoleSender());
    return audiences;
  }
}
