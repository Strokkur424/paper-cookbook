package net.strokkur.paper.cookbook.chattype;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

@SuppressWarnings("UnstableApiUsage")
final class ChatTypeExampleBootstrap implements PluginBootstrap {

  @Override
  public void bootstrap(BootstrapContext context) {
    context.getLifecycleManager().registerEventHandler(LifecycleEvents.DATAPACK_DISCOVERY.newHandler(
      event -> {
        try {
          final URI uri = this.getClass().getResource("/datapack").toURI();
          event.registrar().discoverPack(uri, "provided");
        } catch (URISyntaxException | IOException e) {
          throw new RuntimeException(e);
        }
      }
    ));
  }
}
