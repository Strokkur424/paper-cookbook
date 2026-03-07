# Items example

This example is the first functional plugin example. It showcases a plugin which adds two custom items into the game,
each with different effects. Each of those items is managed by its own class. Both item manager classes share a
common abstract superclass, which helps reduce boilerplate for the individual items.

You can watch preview videos under the [preview section](#preview).

The primary related Paper documentation page is
the [data components API page](https://docs.papermc.io/paper/dev/data-component-api/).

## Plugin structure

The plugin's main class is [ItemsExample.java](src/main/java/net/strokkur/paper/cookbook/items/ItemsExample.java).
Inside its `onEnable` method, the two custom item manager classes are instantiated and registered as event
and command listeners.

The item manager classes share a common superclass. Its source code can be found
in [AbstractItemManager.java](src/main/java/net/strokkur/paper/cookbook/items/AbstractItemManager.java).
It takes care of logic for checking, if an item actually is the custom item, and handing out item stack instances.
It also takes care of the player-give logic inside a command handler and ensuring the custom item cannot be crafted
away.

Following this, we have our two custom item manager classes:
[BroomstickItemManager.java](src/main/java/net/strokkur/paper/cookbook/items/BroomstickItemManager.java)
and [LaserStaffItemManager](src/main/java/net/strokkur/paper/cookbook/items/LaserStaffItemManager.java).
These classes handle the concrete item creation logic and any effects associated with the item.

Lastly, there's one utility
method, [MiniMessageUtil.java](src/main/java/net/strokkur/paper/cookbook/items/util/MiniMessageUtil.java),
which helps reduce the complexity of parsing a MiniMessage string and applying the default no-italics and white color
style.

## Prerequisites

It is strongly recommended that you first understand [event listeners](../01-event-listeners) and
[basic commands](../03-basic-commands), as this example strongly builds up on those.

## Preview

### Broomstick

https://github.com/user-attachments/assets/d43ba50d-2934-4cd9-846e-5b62bc81b97f

### Laser staff

https://github.com/user-attachments/assets/e5726b24-c85e-49b2-93d7-f21fff7b8de1
