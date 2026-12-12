package de.entityglow;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class EntityGlowClient implements ClientModInitializer {
    public static boolean enabled;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("entityglow", "main")
        );

        KeyMapping toggleKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.entityglow.toggle",
                        InputConstants.Type.KEYSYM,
                        GLFW.GLFW_KEY_O,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                enabled = !enabled;

                if (client.player != null) {
                    client.player.displayClientMessage(
                            Component.translatable(enabled
                                    ? "message.entityglow.enabled"
                                    : "message.entityglow.disabled"),
                            true
                    );
                }
            }
        });
    }
}
