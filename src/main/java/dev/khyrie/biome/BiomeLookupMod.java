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
                    var biome = source.getLevel().getBiome(position);
                    String biomeId = biome.unwrapKey()
                        .map(ResourceKey::identifier)
                        .map(Object::toString)
                        .orElse("unknown:unknown");

                    String path = biomeId.substring(biomeId.indexOf(':') + 1);
                    String displayName = toDisplayName(path);
                    source.sendSuccess(
                        () -> Component.literal("What the fuck is this biome? You're in " + displayName + " (" + biomeId + ")."),
                        false
                    );
                    return Command.SINGLE_SUCCESS;
                })));
    }

    private static String toDisplayName(String path) {
        String[] words = path.replace('_', ' ').split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) continue;
            if (!result.isEmpty()) result.append(' ');
            result.append(Character.toUpperCase(word.charAt(0)));
            if (word.length() > 1) result.append(word.substring(1));
        }
        return result.isEmpty() ? "Unknown" : result.toString();
    }
}
