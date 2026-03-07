package net.strokkur.paper.cookbook.items;

import com.destroystokyo.paper.ParticleBuilder;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemLore;
import io.papermc.paper.event.entity.EntityKnockbackEvent;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.strokkur.paper.cookbook.items.util.MiniMessageUtil;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.bukkit.util.Vector;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/// The manager class for our custom laster staff item.
///
/// This class extends [AbstractItemManager]. That means it inherits all methods defined
/// in the [AbstractItemManager]. This also means that all `abstract` methods defined by it
/// need to be implemented in this class.
///
/// The laser staff item creates explosions and particles in a long beam in the direction where
/// the player is currently looking.
@SuppressWarnings("UnstableApiUsage")
class LaserStaffItemManager extends AbstractItemManager {
  // These static values configure the logical values for the staff. In an ideal scenario,
  // you would have these defined inside a config file. However, that goes out of scope
  // of this example, so they are hardcoded instead.
  private static final int RANGE = 100;
  private static final int EXPLOSION_STRENGTH = 3;
  private static final int MIN_EXPLOSION_DISTANCE = 6;
  private static final float EXPLOSION_INTERVAL = 2f;
  private static final float MIN_PARTICLE_DISTANCE = 1f;
  private static final float PARTICLE_INTERVAL = 0.1f;

  /// This set holds the UUIDs of players currently using the staff.
  /// It ensures that players do not take damage from the explosions they themselves cast.
  /// It also grants knockback immunity during that duration.
  ///
  /// A [Set] is a special collection, which may contain a single element only once,
  /// which makes it perfect for simple "is-contained-or-not" checks.
  private final Set<UUID> immunePlayers = new HashSet<>();

  @Override
  protected String getItemKey() {
    return "laser_staff";
  }

  /// The logic in this method is very similar to the one in [BroomstickItemManager#createItemStack()].
  /// You may refer to it in case anything is unclear.
  @Override
  protected ItemStack createItemStack() {
    final ItemStack item = ItemType.STICK.createItemStack();

    item.setData(DataComponentTypes.ITEM_NAME, MiniMessageUtil.parse(
      "<gradient:red:gold><b>Laser Staff"
    ));
    item.setData(DataComponentTypes.LORE, ItemLore.lore()
      .addLine(MiniMessageUtil.parse("<dark_gray>Magic item"))
      .addLine(Component.empty())
      .addLine(MiniMessageUtil.parse("<#e3a07f> A magical item capable of completely "))
      .addLine(MiniMessageUtil.parse("<#e3a07f> obliterating anything in front of it. "))
      .addLine(Component.empty())
      .addLine(MiniMessageUtil.parse("<gray>Press <b><key:key.attack></b> to use"))
    );

    item.setData(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
    item.setData(DataComponentTypes.ITEM_MODEL, Key.key("blaze_rod"));

    return item;
  }

  /// This method declares the main logic for when a player left-clicks the air using the staff.
  @EventHandler
  void onLeftClickWithStaff(PlayerInteractEvent event) {
    // Ensure it is a left click in the air.
    if (event.getAction() != Action.LEFT_CLICK_AIR) {
      return;
    }

    // Ensure that the player is holding the staff.
    if (!event.hasItem() || !isCustomItem(event.getItem())) {
      return;
    }

    // The direction the player is facing
    final Vector lookDirection = event.getPlayer().getEyeLocation().getDirection().normalize();
    // The original location of the player. We use the eye location instead of the player's normal location in order
    // to make everything shoot out from the player's view instead of their feet.
    final Location source = event.getPlayer().getEyeLocation();

    // Add the player to the set of immune players.
    immunePlayers.add(event.getPlayer().getUniqueId());

    // Spawn the explosions. This is just a bunch of fancy logic which does not do much more
    // than create explosions in a line from the player's facing direction.
    for (int i = 0; i < RANGE / EXPLOSION_INTERVAL; i++) {
      final Vector explosionLocation = lookDirection.clone().multiply(EXPLOSION_INTERVAL * i + MIN_EXPLOSION_DISTANCE);
      source.getWorld().createExplosion(source.clone().add(explosionLocation), EXPLOSION_STRENGTH);
    }

    // The explosions are finished, remove the player from the set of immune players.
    immunePlayers.remove(event.getPlayer().getUniqueId());

    // This particle builder defines the particle we will use for the laser.
    final ParticleBuilder builder = Particle.DUST_COLOR_TRANSITION.builder()
      .colorTransition(Color.RED, Color.YELLOW, 5f)
      .location(source)
      .receivers(256, false);

    // Similar logic to the explosion creation loop. Spawn particles in the player's line of sight.
    for (int f = 0; f < RANGE * (1 / PARTICLE_INTERVAL); f += 1) {
      if (PARTICLE_INTERVAL * f < MIN_PARTICLE_DISTANCE) {
        continue;
      }

      final Vector particleLocation = lookDirection.clone().multiply(PARTICLE_INTERVAL * f);
      builder.location(source.clone().add(particleLocation)).spawn();
    }
  }

  @EventHandler
  void onPlayerTakeSelfExplosionDamage(EntityDamageEvent event) {
    if (!(event.getEntity() instanceof Player player)) {
      return;
    }

    if (event.getCause() == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION) {
      event.setCancelled(immunePlayers.contains(player.getUniqueId()));
    }
  }

  @EventHandler
  void onPlayerTakeKnockback(EntityKnockbackEvent event) {
    if (!(event.getEntity() instanceof Player player)) {
      return;
    }

    event.setCancelled(immunePlayers.contains(player.getUniqueId()));
  }
}
