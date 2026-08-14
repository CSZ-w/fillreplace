package com.chens.fillreplace;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FillReplaceMod implements ModInitializer {
	public static final String MOD_ID = "fillreplace";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.playC2S().register(ReplacePayload.TYPE, ReplacePayload.STREAM_CODEC);

		ServerPlayNetworking.registerGlobalReceiver(ReplacePayload.TYPE, (payload, context) -> {
			context.server().execute(() -> {
				if (!context.player().isCreative()) {
					context.player().sendSystemMessage(Component.literal("FillReplace: only available in creative mode."));
					return;
				}
				int replaced = ReplaceHandler.replace(
					context.player().serverLevel(),
					payload.pos1(),
					payload.pos2(),
					payload.sourceItem(),
					payload.targetItem()
				);
				context.player().sendSystemMessage(Component.literal("FillReplace: replaced " + replaced + " item(s)."));
			});
		});

		LOGGER.info("FillReplace loaded!");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
