package com.chens.fillreplace.client;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.AABB;

/**
 * Draws a green wireframe box around the current selection using the vanilla
 * Gizmos system (the same mechanism vanilla debug renderers use), green to
 * distinguish it from Litematica's boxes.
 */
public final class SelectionRenderer {
	private SelectionRenderer() {
	}

	public static void register() {
		WorldRenderEvents.BEFORE_DEBUG_RENDER.register(context -> {
			if (!SelectionManager.isComplete()) {
				return;
			}
			BlockPos p1 = SelectionManager.getPos1();
			BlockPos p2 = SelectionManager.getPos2();

			AABB box = new AABB(
				Math.min(p1.getX(), p2.getX()),
				Math.min(p1.getY(), p2.getY()),
				Math.min(p1.getZ(), p2.getZ()),
				Math.max(p1.getX(), p2.getX()) + 1.0,
				Math.max(p1.getY(), p2.getY()) + 1.0,
				Math.max(p1.getZ(), p2.getZ()) + 1.0
			);

			Gizmos.cuboid(box, GizmoStyle.stroke(ARGB.colorFromFloat(1.0F, 0.0F, 1.0F, 0.0F)));
		});
	}
}
