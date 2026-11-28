package dev.khyrie.biome;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.registry.Registries;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public final class BiomeLookupMod implements ModInitializer {
    private static final String COMMAND = "whatthefuckisthisbiome";

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(CommandManager.literal(COMMAND)
                .executes(context -> {
                    var player = context.getSource().getPlayerOrThrow();
                    var world = context.getSource().getWorld();
                    var pos = player.getBlockPos();
                    var entry = world.getBiome(pos);
                    Identifier id = world.getRegistryManager()
                        .getOrThrow(net.minecraft.registry.RegistryKeys.BIOME)
                        .getId(entry.value());

                    String biomeId = id == null ? "unknown" : id.toString();
                    String displayName = entry.value().getClass().getSimpleName();
                    Text message = Text.literal("What the fuck is this biome? It's " + biomeId + ".");
                    context.getSource().sendFeedback(() -> message, false);
                    return 1;
                })));
    }
}
