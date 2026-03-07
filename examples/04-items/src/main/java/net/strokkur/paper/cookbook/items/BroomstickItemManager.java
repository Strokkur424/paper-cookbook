package net.strokkur.paper.cookbook.items;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemLore;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.strokkur.paper.cookbook.items.util.MiniMessageUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.jspecify.annotations.Nullable;

/// The manager class for our custom broomstick item.
///
/// This class extends [AbstractItemManager]. That means it inherits all methods defined
/// in the [AbstractItemManager]. This also means that all `abstract` methods defined by it
/// need to be implemented in this class.
///
/// The broomstick custom item is one which allows you to fly while holding the item in your hand. For this,
/// there are two events we care about:
/// 1. If a player's slot changes, we have to check whether the player is still holding/now holding the broomstick.
/// 2. If a player changes their hotbar slot, we also have to do the above-mentioned check.
@SuppressWarnings("UnstableApiUsage")
public class BroomstickItemManager extends AbstractItemManager {

  @Override
  protected String getItemKey() {
    return "broomstick";
  }

  @Override
  protected ItemStack createItemStack() {
    // ItemType is relatively new API, using it currently results in an unstable api warning, however
    // you can ignore it. Create a new item stack:
    final ItemStack is = ItemType.STICK.createItemStack();

    // Items in Minecraft operate on item components, they have since version 1.20.5. Paper added API for
    // item components in 1.21.3. All logic goes through this setData method.
    is.setData(DataComponentTypes.ITEM_NAME, MiniMessageUtil.parse("<gradient:#4b52db:#4baddb><b>Flying Broomstick"));
    is.setData(DataComponentTypes.LORE, ItemLore.lore()
      .addLine(MiniMessageUtil.parse("<dark_gray>Witchcraft Item"))
      .addLine(Component.empty())
      .addLine(MiniMessageUtil.parse(" <#5780b5>Allows the holder to fly "))
      .addLine(MiniMessageUtil.parse(" <#5780b5>in the air for unlimited time. "))
      .addLine(Component.empty())
      .addLine(MiniMessageUtil.parse("<gray><b>Hold</b> to fly"))
    );

    // The item model data component type allows us to change how an item looks. We use it here to change the
    // model to a brush, without affecting the actual item logic, meaning you will not be able to brush
    // suspicios sand with your broomstick.
    is.setData(DataComponentTypes.ITEM_MODEL, Key.key("brush"));

    // Return the finished item.
    return is;
  }

  /// A simple utility method for checking whether any one of those two items is a custom item.
  /// This also sets the player's flying status.
  /// - `setAllowFlight` toggles whether a player may start/stop flying by double-pressing the jump key.
  /// = `setFlying` toggles whether a player is currently flying. This has no effect if the player is on the ground.
  private void updatePlayer(Player player, @Nullable ItemStack first, @Nullable ItemStack second) {
    final boolean mayFly = isCustomItem(first) || isCustomItem(second);
    player.setAllowFlight(mayFly);
    player.setFlying(mayFly);
  }

  @EventHandler
  void onPlayerSwitchSlots(PlayerItemHeldEvent event) {
    updatePlayer(
      event.getPlayer(),
      event.getPlayer().getInventory().getItem(event.getNewSlot()),
      event.getPlayer().getInventory().getItemInOffHand()
    );
  }

  @EventHandler
  void onPlayerSlotChange(PlayerInventorySlotChangeEvent event) {
    updatePlayer(
      event.getPlayer(),
      event.getPlayer().getInventory().getItemInMainHand(),
      event.getPlayer().getInventory().getItemInOffHand()
    );
  }
}
