package net.strokkur.paper.cookbook.chattype;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.SignedMessageResolver;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.chat.SignedMessage;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.CommandSender;

final class BroadcastManager {
  private static final ChatType CHAT_TYPE_BROADCAST = ChatType.chatType(Key.key("example:broadcast"));

  private final Audience broadcastAudience;

  public BroadcastManager(Audience broadcastAudience) {
    this.broadcastAudience = broadcastAudience;
  }

  public LiteralCommandNode<CommandSourceStack> createCommand() {
    return Commands.literal("broadcast")
      .requires(source -> source.getSender().isOp())
      .then(Commands.argument("message", ArgumentTypes.signedMessage())
        .executes(ctx -> {
          ctx.getArgument("message", SignedMessageResolver.class)
            .resolveSignedMessage("message", ctx)
            .thenAccept(signedMessage -> broadcast(
              ctx.getSource().getSender(),
              signedMessage
            ));
          return 1;
        })
      )
      .build();
  }

  private void broadcast(CommandSender sender, SignedMessage signedMessage) {
    final Component format = MiniMessage.miniMessage().deserialize(
      "<b><gradient:dark_red:red>BROADCAST</b> <sender> <dark_gray>»</dark_gray>",
      Placeholder.component("sender", sender.name())
    );

    broadcastAudience.sendMessage(signedMessage, CHAT_TYPE_BROADCAST.bind(format, sender.name()));
  }
}
