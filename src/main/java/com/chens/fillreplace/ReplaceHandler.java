package com.chens.fillreplace;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Scans every block entity inside [pos1, pos2] and, for each container,
 * replaces stacks matching {@code sourceStack}'s item with a copy of
 * {@code targetStack} (preserving the source stack's count and the target
 * stack's components, e.g. its custom name).
 */
public final class ReplaceHandler {
	private ReplaceHandler() {
	}

	public static int replace(ServerLevel level, BlockPos pos1, BlockPos pos2, ItemStack sourceStack, ItemStack targetStack) {
		BlockPos min = new BlockPos(
			Math.min(pos1.getX(), pos2.getX()),
			Math.min(pos1.getY(), pos2.getY()),
			Math.min(pos1.getZ(), pos2.getZ())
		);
		BlockPos max = new BlockPos(
			Math.max(pos1.getX(), pos2.getX()),
			Math.max(pos1.getY(), pos2.getY()),
			Math.max(pos1.getZ(), pos2.getZ())
		);

		int replaced = 0;
		for (int x = min.getX(); x <= max.getX(); x++) {
			for (int y = min.getY(); y <= max.getY(); y++) {
				for (int z = min.getZ(); z <= max.getZ(); z++) {
					BlockPos pos = new BlockPos(x, y, z);
					BlockEntity blockEntity = level.getBlockEntity(pos);
					if (blockEntity instanceof Container container) {
						for (int i = 0; i < container.getContainerSize(); i++) {
							ItemStack stack = container.getItem(i);
							if (!stack.isEmpty() && ItemStack.isSameItemSameComponents(sourceStack, stack)) {
								container.setItem(i, targetStack.copyWithCount(stack.getCount()));
								replaced++;
							}
						}
						container.setChanged();
					}
				}
			}
		}
		return replaced;
	}
}
