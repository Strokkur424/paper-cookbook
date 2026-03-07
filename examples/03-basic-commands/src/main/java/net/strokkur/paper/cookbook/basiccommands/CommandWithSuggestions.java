package net.strokkur.paper.cookbook.basiccommands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Server;
import org.bukkit.entity.Player;

import java.util.Collection;

class CommandWithSuggestions implements BasicCommand {
  private final Server server;

  public CommandWithSuggestions(final Server server) {
    this.server = server;
  }

  @Override
  public void execute(CommandSourceStack stack, String[] args) {
    stack.getSender().sendRichMessage("You entered: <aqua><message>",
      Placeholder.unparsed("message", String.join(" ", args))
    );
  }

  @Override
  public Collection<String> suggest(final CommandSourceStack commandSourceStack, final String[] args) {
    // Retrieve all currently online players
    return server.getOnlinePlayers().stream()
      // Get the players' names
      .map(Player::getName)
      // Only suggest player names if no args are given or if the player name starts with the current word
      .filter(name -> args.length == 0 || name.toLowerCase().startsWith(args[args.length - 1].toLowerCase()))
      // Convert this stream to a list to satisfy the return value
      .toList();
  }
}
