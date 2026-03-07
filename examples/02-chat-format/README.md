# Chat format example

This example showcases a simple way how you can utilize the `AsyncChatEvent` to create a nice-looking
chat format, as seen in the screenshot below:

![](../../.public/chatformat.png)

Key for that is the [`ChatRenderer`](https://jd.papermc.io/paper/io/papermc/paper/chat/ChatRenderer.html)!

In this example, we format chat using the following MiniMessage string:
```xml
<sender_head> <gold><sender></gold> <c:dark_gray>»</c> <message>
```

## Plugin structure

All code is contained
within [ChatFormatExample.java](src/main/java/net/strokkur/paper/cookbook/chatformat/ChatFormatExample.java).

## Prerequisites

In order to fully understand this example, it is recommended you check out the [event listeners](../01-event-listeners)
example first!
