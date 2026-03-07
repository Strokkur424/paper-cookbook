package net.strokkur.paper.cookbook.basiccommands;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Set;

@SuppressWarnings("UnstableApiUsage")
public final class BasicCommandsExample extends JavaPlugin {

  @Override
  public void onLoad() {
    // Simple way
    registerCommand("clearinv", (stack, args) -> {
      if (stack.getExecutor() instanceof Player player) {
        player.getInventory().clear();
        player.sendRichMessage("<green>Your inventory has been cleared.");
      }
    });

    // Full way (description + aliases)
    registerCommand(
      // The name of the command
      "give-sword",
      // The description of the command
      "Give yourself a sword",
      // A set of aliases
      Set.of("gives"),
      // The command handler
      (stack, args) -> {
        // Only give a sword, if a player executed that command
        if (stack.getExecutor() instanceof Player player) {
          player.give(ItemType.DIAMOND_SWORD.createItemStack());
          player.sendRichMessage("<aqua>You have been given a diamond sword!");
        } else {
          // No player executed that command, send an error
          stack.getSender().sendRichMessage("<red>This command requires a player.");
        }
      }
    );

    // With a method reference
    registerCommand("broadcast", Set.of("bc"), this::executeMessage);

    // With a class implementing BasicCommand
    registerCommand("permissioncommand", new CommandWithPermission(this));
    registerCommand("talkback", new CommandWithSuggestions(getServer()));
  }

  private void executeMessage(CommandSourceStack stack, String[] args) {
    getServer().sendRichMessage("<b><red>BROADCAST</b> <gray>(<sender>)</gray> <c:dark_gray>»</c> <message>",
      Placeholder.component("sender", stack.getSender().name()),
      Placeholder.parsed("message", String.join(" ", args))
    );
  }
}
