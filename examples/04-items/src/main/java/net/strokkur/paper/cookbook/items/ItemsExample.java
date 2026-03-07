package net.strokkur.paper.cookbook.items;

import org.bukkit.plugin.java.JavaPlugin;

public final class ItemsExample extends JavaPlugin {

  @Override
  public void onEnable() {
    final BroomstickItemManager broomstickItemManager = new BroomstickItemManager();
    getServer().getPluginManager().registerEvents(broomstickItemManager, this);
    registerCommand("givebroomstick", broomstickItemManager);

    final LaserStaffItemManager laserStaffItemManager = new LaserStaffItemManager();
    getServer().getPluginManager().registerEvents(laserStaffItemManager, this);
    registerCommand("givelaserstaff", laserStaffItemManager);
  }
}
