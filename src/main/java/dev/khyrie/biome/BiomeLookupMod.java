package dev.khyrie.biome;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public final class BiomeLookupMod implements ModInitializer {
    private static final String COMMAND = "whatthefuckisthisbiome";

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal(COMMAND)
                .executes(context -> {
                    CommandSourceStack source = context.getSource();
                    var player = source.getPlayerOrException();
                    BlockPos position = player.blockPosition();
                    var biomeHolder = source.getLevel().getBiome(position);
                    String biomeId = biomeHolder.unwrapKey()
                        .map(ResourceKey::location)
                        .map(Object::toString)
                        .orElse("unknown biome");

                    source.sendSuccess(
                        () -> Component.literal("What the fuck is this biome? It's " + biomeId + "."),
                        false
                    );
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
