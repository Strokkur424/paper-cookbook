package net.strokkur.paper.cookbook.basiccommands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.plugin.java.JavaPlugin;

class CommandWithPermission implements BasicCommand {
  private final JavaPlugin plugin;

  public CommandWithPermission(final JavaPlugin plugin) {
    this.plugin = plugin;
  }

  @Override
  public void execute(CommandSourceStack stack, String[] args) {
    plugin.getSLF4JLogger().info("{} has executed a command with a permission!", stack.getSender().getName());
    stack.getSender().sendRichMessage("<yellow><i>Nothing happens");
  }

  @Override
  public String permission() {
    // This permission is required. If a player does not have this permission, they can
    // neither see nor execute this command.
    return "permissioncommand.use";
  }
}
