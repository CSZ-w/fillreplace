package com.chens.fillreplace.client;

import com.chens.fillreplace.ReplacePayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class FillReplaceModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		registerSelectionEvents();
		registerCommand();
		SelectionRenderer.register();
	}

	private static void registerSelectionEvents() {
		// Left-click with a stick: corner 1.
		AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {
			if (!world.isClientSide() || !(player instanceof LocalPlayer clientPlayer) || !isSelectionWand(clientPlayer.getMainHandItem())) {
				return InteractionResult.PASS;
			}
			if (!pos.equals(SelectionManager.getPos1())) {
				SelectionManager.setPos1(pos);
				clientPlayer.displayClientMessage(Component.literal("FillReplace: corner 1 = " + pos.toShortString()), false);
			}
			return InteractionResult.FAIL;
		});

		// Right-click with a stick: corner 2.
		UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
			if (!world.isClientSide() || !(player instanceof LocalPlayer clientPlayer) || !isSelectionWand(clientPlayer.getMainHandItem())) {
				return InteractionResult.PASS;
			}
			if (!hitResult.getBlockPos().equals(SelectionManager.getPos2())) {
				SelectionManager.setPos2(hitResult.getBlockPos());
				clientPlayer.displayClientMessage(Component.literal("FillReplace: corner 2 = " + hitResult.getBlockPos().toShortString()), false);
			}
			return InteractionResult.FAIL;
		});
	}

	private static boolean isSelectionWand(ItemStack stack) {
		return stack.getItem() == Items.FLINT;
	}

	private static void registerCommand() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommandManager.literal("fillreplace")
				.executes(context -> {
					FabricClientCommandSource source = context.getSource();
					LocalPlayer player = source.getPlayer();

					if (!SelectionManager.isComplete()) {
						source.sendError(Component.literal("FillReplace: selection incomplete. Use flint: left-click = corner 1, right-click = corner 2."));
						return 0;
					}

					ItemStack sourceStack = player.getOffhandItem();
					ItemStack targetStack = player.getMainHandItem();
					if (sourceStack.isEmpty() || targetStack.isEmpty()) {
						source.sendError(Component.literal("FillReplace: offhand = source filler, mainhand = target filler."));
						return 0;
					}

					if (!player.isCreative()) {
						source.sendError(Component.literal("FillReplace: only available in creative mode."));
						return 0;
					}

					ClientPlayNetworking.send(new ReplacePayload(
						SelectionManager.getPos1(),
						SelectionManager.getPos2(),
						sourceStack,
						targetStack
					));

					source.sendFeedback(Component.literal("FillReplace: replacing filler items in selection..."));
					return 1;
				})
			);
		});
	}
}
