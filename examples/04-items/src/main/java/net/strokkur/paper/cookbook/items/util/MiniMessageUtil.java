package net.strokkur.paper.cookbook.items.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;

/// A simple utility class for working with MiniMessage.
public class MiniMessageUtil {

  /// Parses the MiniMessage-formatted string and ensures that the component
  /// is not styled in italics or a color different from white. This is important
  /// when setting item lore components.
  public static Component parse(String message) {
    return MiniMessage.miniMessage().deserialize(message)
      .decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE)
      .colorIfAbsent(NamedTextColor.WHITE);
  }
}
