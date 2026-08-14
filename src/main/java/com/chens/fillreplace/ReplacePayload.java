package com.chens.fillreplace;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

/**
 * Client -> server payload: carries the two selection corners and the
 * source/target filler items (offhand = source, mainhand = target).
 */
public record ReplacePayload(BlockPos pos1, BlockPos pos2, ItemStack sourceItem, ItemStack targetItem) implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<ReplacePayload> TYPE = new CustomPacketPayload.Type<>(FillReplaceMod.id("replace"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ReplacePayload> STREAM_CODEC = StreamCodec.composite(
		BlockPos.STREAM_CODEC, ReplacePayload::pos1,
		BlockPos.STREAM_CODEC, ReplacePayload::pos2,
		ItemStack.OPTIONAL_STREAM_CODEC, ReplacePayload::sourceItem,
		ItemStack.OPTIONAL_STREAM_CODEC, ReplacePayload::targetItem,
		ReplacePayload::new
	);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
