package net.strokkur.paper.cookbook.chatformat;

import io.papermc.paper.chat.ChatRenderer;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ObjectComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.object.ObjectContents;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

/// [Main Paper docs page](https://docs.papermc.io/paper/dev/chat-events/).
public final class ChatFormatExample extends JavaPlugin implements Listener {

  @Override
  public void onEnable() {
    // Register this class as a listener.
    getServer().getPluginManager().registerEvents(this, this);
  }

  /// If you want to change the chat format, you can use the chat renderer.
  /// There are two types of chat renderers:
  /// - The "viewer-aware" [ChatRenderer]
  /// - And the "viewer-unaware" [ChatRenderer.ViewerUnaware]
  ///
  /// The simplest way to implement the chat renderer is through the use of a lambda.
  ///
  /// For viewer-aware renderers, you can use the following lambda:
  /// ```java
  /// event.renderer((source, sourceDisplayName, message, viewer) -> {
  ///   return Component.text("Format");
  /// });
  /// ```
  ///
  /// For viewer-unaware renderers, you can simply leave out the viewer parameter
  /// and wrap your lambda in a [ChatRenderer#viewerUnaware(io.papermc.paper.chat.ChatRenderer.ViewerUnaware)] method call:
  /// ```java
  /// event.renderer(ChatRenderer.viewerUnaware((source, sourceDisplayName, message) -> {
  ///   return Component.text("Format");
  /// }));
  /// ```
  @EventHandler
  void onPlayerChat(AsyncChatEvent event) {
    event.renderer(ChatRenderer.viewerUnaware((source, sourceDisplayName, message) -> {
      // We obtain a head object component for the sender of the message for display in the chat message.
      final ObjectComponent head = Component.object(ObjectContents.playerHead(event.getPlayer().getUniqueId()));

      // The MiniMessage format of the chat message.
      return MiniMessage.miniMessage().deserialize(
        "<sender_head> <gold><sender></gold> <c:dark_gray>»</c> <message>",
        Placeholder.component("sender_head", head),
        Placeholder.component("sender", sourceDisplayName),
        Placeholder.component("message", message)
      );
    }));
  }
}
