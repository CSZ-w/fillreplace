package com.chens.fillreplace.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Draws a green wireframe box around the current selection, green to distinguish
 * it from Litematica's boxes.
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

			double minX = Math.min(p1.getX(), p2.getX());
			double minY = Math.min(p1.getY(), p2.getY());
			double minZ = Math.min(p1.getZ(), p2.getZ());
			double maxX = Math.max(p1.getX(), p2.getX()) + 1.0;
			double maxY = Math.max(p1.getY(), p2.getY()) + 1.0;
			double maxZ = Math.max(p1.getZ(), p2.getZ()) + 1.0;

			PoseStack poseStack = context.matrices();
			Vec3 camera = context.gameRenderer().getMainCamera().position();

			poseStack.pushPose();
			poseStack.translate(-camera.x, -camera.y, -camera.z);
			Matrix4f matrix = poseStack.last().pose();
			VertexConsumer vertexConsumer = context.consumers().getBuffer(RenderType.lines());

			drawBoxOutline(matrix, vertexConsumer, minX, minY, minZ, maxX, maxY, maxZ, 0.0f, 1.0f, 0.0f, 0.9f);

			poseStack.popPose();
		});
	}

	private static void drawBoxOutline(Matrix4f matrix, VertexConsumer vc, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, float r, float g, float b, float a) {
		// Bottom face.
		line(vc, matrix, minX, minY, minZ, maxX, minY, minZ, r, g, b, a);
		line(vc, matrix, maxX, minY, minZ, maxX, minY, maxZ, r, g, b, a);
		line(vc, matrix, maxX, minY, maxZ, minX, minY, maxZ, r, g, b, a);
		line(vc, matrix, minX, minY, maxZ, minX, minY, minZ, r, g, b, a);
		// Top face.
		line(vc, matrix, minX, maxY, minZ, maxX, maxY, minZ, r, g, b, a);
		line(vc, matrix, maxX, maxY, minZ, maxX, maxY, maxZ, r, g, b, a);
		line(vc, matrix, maxX, maxY, maxZ, minX, maxY, maxZ, r, g, b, a);
		line(vc, matrix, minX, maxY, maxZ, minX, maxY, minZ, r, g, b, a);
		// Vertical edges.
		line(vc, matrix, minX, minY, minZ, minX, maxY, minZ, r, g, b, a);
		line(vc, matrix, maxX, minY, minZ, maxX, maxY, minZ, r, g, b, a);
		line(vc, matrix, maxX, minY, maxZ, maxX, maxY, maxZ, r, g, b, a);
		line(vc, matrix, minX, minY, maxZ, minX, maxY, maxZ, r, g, b, a);
	}

	private static void line(VertexConsumer vc, Matrix4f matrix, double x1, double y1, double z1, double x2, double y2, double z2, float r, float g, float b, float a) {
		vc.addVertex(matrix, (float) x1, (float) y1, (float) z1).setColor(r, g, b, a).setNormal(0.0f, 1.0f, 0.0f);
		vc.addVertex(matrix, (float) x2, (float) y2, (float) z2).setColor(r, g, b, a).setNormal(0.0f, 1.0f, 0.0f);
	}
}
