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

/// Primary color: #d1a7eb
/// Accent color: #a534eb
final class StaffChatManager {
  private static final ChatType CHAT_TYPE_STAFF_CHAT = ChatType.chatType(Key.key("example:staff_chat"));

  private final Audience audience;

  public StaffChatManager(Audience audience) {
    this.audience = audience;
  }

  public LiteralCommandNode<CommandSourceStack> createCommand() {
    return Commands.literal("staffchat")
      .requires(source -> source.getSender().isOp())
      .then(Commands.argument("message", ArgumentTypes.signedMessage())
        .executes(ctx -> {
          ctx.getArgument("message", SignedMessageResolver.class)
            .resolveSignedMessage("message", ctx)
            .thenAccept(signedMessage -> sendStaffChatMessage(
              ctx.getSource().getSender(),
              signedMessage
            ));
          return 1;
        })
      )
      .build();
  }

  private void sendStaffChatMessage(CommandSender sender, SignedMessage signedMessage) {
    final Component format = MiniMessage.miniMessage().deserialize(
      "<b><#a534eb>STAFFCHAT</b> <sender> <dark_gray>»</dark_gray>",
      Placeholder.component("sender", sender.name())
    );

    audience.sendMessage(signedMessage, CHAT_TYPE_STAFF_CHAT.bind(format, sender.name()));
  }
}
