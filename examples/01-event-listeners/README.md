# Event listeners example

This example shows one of the most fundamental concepts of working with Paper: listening to events!

This concept is documented on the [official Paper docs site](https://docs.papermc.io/paper/dev/event-listeners/).

All events have to be declared inside classes implementing the [
`Listener`](https://jd.papermc.io/paper/org/bukkit/event/Listener.html)
interface, which is a simple "tagging" interface. Its usage looks as follows:

```java
class YourListenerClass implements Listener {
  // ...
}
```

Inside such listener classes, you can add **event handlers**, which are methods annotated using `@EventHandler`:

```java
class YourListenerClass implements Listener {

  @EventHandler
  void onPlayerJump(PlayerJumpEvent event) {
    // run logic whenever a player jumps
  }
}
```

Events are generally registered using the plugin manager:

```java
PluginManager manager = ...;
manager.registerEvents(new YourListenerClass(), yourPluginInstance);
```

## Example structure

The plugin main file is located
under [EventListenersExample.java](src/main/java/net/strokkur/paper/cookbook/eventlisteners/EventListenersExample.java).
Its `onEnable` method contains the code for obtaining a `PluginManager` and registering your listeners.

A dedicated listener source file example can be found
under [OtherClassListener.java](src/main/java/net/strokkur/paper/cookbook/eventlisteners/OtherClassListener.java).
