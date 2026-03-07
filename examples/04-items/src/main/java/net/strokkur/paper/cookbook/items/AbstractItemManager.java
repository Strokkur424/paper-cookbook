package net.strokkur.paper.cookbook.items;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;

/// A class for shared, otherwise duplicate item manager logic. This class is notable in multiple ways:
/// 1. For once, it is an event listener, whose event handler [#onAttemptCraftWithCustomItem(org.bukkit.event.inventory.CraftItemEvent)]
///    avoids the item managed by any subclasses to be crafted away.
/// 2. For seconds, it implements the [BasicCommand] interface, functioning as a command handler as well.
///
/// It is a perfect example on how you can reuse the same class for multiple connected use cases.
///
/// In real scenarios, you would want to separate the command logic away into its own class, which
/// simply calls the item manager, since the manager does not need to know that commands can be given
/// via command. However, in the goal of reducing code repetition and classes, it does regardless.
abstract class AbstractItemManager implements Listener, BasicCommand {
  /// A [NamespacedKey] is a unique identifier Minecraft operates on. In this case,
  /// the key would be generated as `example:<itemkey>`.
  private final NamespacedKey key = new NamespacedKey("example", getItemKey());
  /// We create the item stack once and store it in a field. This results in the item creation
  /// code only being called once, which improves performance.
  private final ItemStack item = finalizeItemStack();

  /// This abstract method has no body. Its implementation is defined in any classes
  /// which **extend** this one.
  ///
  /// The item key is just the name of the item. It is used in the [#key].
  protected abstract String getItemKey();

  /// Same idea here as well. Method declaration, but the implementation is left
  /// to any subclasses.
  ///
  /// This method actually creates the custom item stack.
  protected abstract ItemStack createItemStack();

  /// The basic command handler for when the `/give<item>` command is ran.
  /// It gives the executing player the item stack.
  @Override
  public void execute(final CommandSourceStack stack, final String[] args) {
    if (stack.getExecutor() instanceof Player player) {
      player.give(getItemStack());
    }
  }

  /// A little wrapper method for logic that needs doing before the item stack can be 'finally' created.
  /// This is shared logic relevant for all custom items. In this case, we set a persistent data container
  /// value.
  ///
  /// Persistent data containers are data stores, which are unique to a specific item and can hold information.
  /// They are persistent, meaning saved data persists across server restarts, as it is stored alongside the
  /// item's own data.
  private ItemStack finalizeItemStack() {
    final ItemStack is = createItemStack();
    is.editPersistentDataContainer(pdc -> pdc.set(key, PersistentDataType.BOOLEAN, true));
    return is;
  }

  /// A simple check for whether a given item stack is our custom item. This is done by checking,
  /// whether that item has a PDC entry for our defined key.
  public final boolean isCustomItem(final @Nullable ItemStack is) {
    return is != null && is.getPersistentDataContainer().has(key);
  }

  /// Gets a new item stack instance for our custom item. We run [#clone()]`
  /// on the item before so that a new object is created, which ensures that
  /// if the return object is modified, that modification is not reflected
  /// on our source custom itemstack in the [#item] field.
  public final ItemStack getItemStack() {
    return item.clone();
  }

  /// An event handler which denies a player attempting to craft another item
  /// *using* our custom item.
  @EventHandler
  void onAttemptCraftWithCustomItem(CraftItemEvent event) {
    // This stream obtains all items from the crafting grid and checks, if any single one of them is a custom item.
    final boolean usesCustomItem = Arrays.stream(event.getInventory().getMatrix())
      .anyMatch(this::isCustomItem);

    // If at least one of them is our custom item, deny the crafting result.
    if (usesCustomItem) {
      event.setResult(Event.Result.DENY);
    }
  }
}
