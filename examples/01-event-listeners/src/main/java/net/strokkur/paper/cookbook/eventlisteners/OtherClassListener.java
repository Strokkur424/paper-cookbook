package net.strokkur.paper.cookbook.eventlisteners;

import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.util.Vector;

class OtherClassListener implements Listener {

  /// This handler runs each time the player starts or
  /// stops sneaking. You can see more details
  /// at the [PlayerToggleSneakEvent] Javadoc.
  @EventHandler
  void onPlayerSneak(PlayerToggleSneakEvent event) {
    if (event.isSneaking()) {
      // If the player started sneaking, apply a velocity
      final Player player = event.getPlayer();
      final Vector velocity = player.getEyeLocation().getDirection().normalize();

      player.setVelocity(player.getVelocity().add(velocity));
    }
  }

  /// Some events are very generic. Like if you want to cancel
  /// fall damage, you need to cancel the [EntityDamageEvent].
  /// However, you need to ensure that the event is only
  /// canceled if it's actually a player taking fall damage.
  /// Generic events like this typically have ways you can
  /// check event state. Consulting the
  /// [Javadocs](https://jd.papermc.io/paper/org/bukkit/event/entity/EntityDamageEvent.html)
  /// is never a bad idea!
  @EventHandler
  void onPlayerTakeFallDamage(EntityDamageEvent event) {
    // If the entity taking damage is not a player, don't run the rest of the code
    if (event.getEntityType() != EntityType.PLAYER) {
      // Not a player
      return;
    }

    // If the damage cause is not fall damage, don't run the rest of the code
    if (event.getCause() != EntityDamageEvent.DamageCause.FALL) {
      // Not fall damage
      return;
    }

    // We now know for certain, that a player took fall damage. Cancel the event.
    // Canceling events results in their effect not happening. For damage events,
    // that means no damage is actually applied.
    event.setCancelled(true);
  }
}
