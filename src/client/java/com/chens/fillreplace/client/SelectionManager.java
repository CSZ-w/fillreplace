package com.chens.fillreplace.client;

import net.minecraft.core.BlockPos;

/**
 * Holds the current client-side selection: two corners chosen with a stick
 * (left-click = corner 1, right-click = corner 2).
 */
public final class SelectionManager {
	private static BlockPos pos1;
	private static BlockPos pos2;

	private SelectionManager() {
	}

	public static void setPos1(BlockPos pos) {
		pos1 = pos;
	}

	public static void setPos2(BlockPos pos) {
		pos2 = pos;
	}

	public static BlockPos getPos1() {
		return pos1;
	}

	public static BlockPos getPos2() {
		return pos2;
	}

	public static boolean isComplete() {
		return pos1 != null && pos2 != null;
	}

	public static void clear() {
		pos1 = null;
		pos2 = null;
	}
}
