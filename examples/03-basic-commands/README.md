# Basic command examples

An example for Paper's basic
commands. [Paper docs page](https://docs.papermc.io/paper/dev/command-api/misc/basic-command/).

This example registers a total of 4 commands with the goal of showing how registration of basic commands works.
All of the logic goes through the [
`registerCommand`](https://jd.papermc.io/paper/org/bukkit/plugin/java/JavaPlugin.html#registerCommand(java.lang.String,io.papermc.paper.command.brigadier.BasicCommand))
method and its overloads, which additionally allow you to specify the command description or aliases.

![Broadcast command preview](../../.public/basiccommand.png)

## Plugin structure

All the command registration code is contained within
[BasicCommandExample.java](src/main/java/net/strokkur/paper/cookbook/basiccommands/BasicCommandsExample.java).
The commands are registered inside the `onLoad` method, however commands may be registered inside `onEnable` as well.

Basic commands can be implemented using lambdas/method references (as the first three examples show), but may
also be implemented using a full class. For this, the following classes are used:

- [CommandWithPermission.java](src/main/java/net/strokkur/paper/cookbook/basiccommands/CommandWithPermission.java),
  which shows the method you need to override in order to be able to add a permission check.
- [CommandWithSuggestions.java](src/main/java/net/strokkur/paper/cookbook/basiccommands/CommandWithSuggestions.java),
  which showcases command suggestions.
