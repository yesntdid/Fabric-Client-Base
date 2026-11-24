package yesnt.did.clientbase.core.util.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import yesnt.did.clientbase.core.util.Util;

import static yesnt.did.clientbase.core.Globals.mc;

public interface RenderBoxUtils {

    void render(WorldRenderContext context);

    default void filledBox(WorldRenderContext context, boolean enBlend,boolean enDepthT,boolean dMask, float red, float green, float blue, float alpha, double size, boolean atFeet,boolean cull) {
        PoseStack poseStack = context.matrixStack();
        if (poseStack == null) return;
        Camera camera = context.camera();
        Vec3 camPos = camera.getPosition();
        poseStack.pushPose();
        poseStack.translate(-camPos.x, -camPos.y, -camPos.z);
        Matrix4f matrix = poseStack.last().pose();

        if (enBlend) {
            RenderSystem.enableBlend();
        } else {
            RenderSystem.disableBlend();
        }

        if (enDepthT) {
            RenderSystem.enableDepthTest();
        } else {
            RenderSystem.disableDepthTest();
        }

        if (dMask) {
            RenderSystem.depthMask(true);
        } else {
            RenderSystem.depthMask(false);
        }

        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer buffer = bufferSource.getBuffer(RenderType.debugSectionQuads());

        if (!cull) RenderSystem.disableCull();

        AABB box;
        if (atFeet) {
            assert mc.player != null;
            double x = mc.player.getX() - 0.5;
            double y = mc.player.getY();
            double z = mc.player.getZ() -  0.5;

            box = new AABB(x, y, z, x + size, y + size, z + size);
        } else {
            box = new AABB(0, 67, 0, size, 67 + size, size);
        }

        float x0 = (float) box.minX;
        float y0 = (float) box.minY;
        float z0 = (float) box.minZ;

        float x1 = (float) box.maxX;
        float y1 = (float) box.maxY;
        float z1 = (float) box.maxZ;

        drawFilledBox(buffer,matrix, x0,y0,z0,x1,y1,z1, red,green,blue,alpha);

        poseStack.popPose();
        bufferSource.endBatch(RenderType.debugSectionQuads());

    }
    default void filledBox(WorldRenderContext context, AABB box, float red, float green, float blue, float alpha, boolean atFeet,boolean cull) {
        PoseStack poseStack = context.matrixStack();
        if (poseStack == null) return;
        Camera camera = context.camera();
        Vec3 camPos = camera.getPosition();
        poseStack.pushPose();
        poseStack.translate(-camPos.x, -camPos.y, -camPos.z);
        Matrix4f matrix = poseStack.last().pose();

        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer buffer = bufferSource.getBuffer(RenderType.debugSectionQuads());

        if (!cull) RenderSystem.disableCull();

        RenderSystem.disableDepthTest();
        RenderSystem.enableBlend();
        //RenderSystem.depthMask(false);

        float x0 = (float) box.minX;
        float y0 = (float) box.minY;
        float z0 = (float) box.minZ;

        float x1 = (float) box.maxX;
        float y1 = (float) box.maxY;
        float z1 = (float) box.maxZ;

        drawFilledBox(buffer,matrix, x0,y0,z0,x1,y1,z1, red,green,blue,alpha);

        poseStack.popPose();
        bufferSource.endBatch(RenderType.debugSectionQuads());

    }
    default void wiredBox() {

    }
    default void linse() {

    }

    default void drawFilledBox(VertexConsumer buffer,Matrix4f matrix, float x0,float y0,float z0,float x1,float y1,float z1, float r,float g,float b,float a) {
        // West Face
        face(buffer,matrix, x0,y0,z0, x0,y0,z1, x0,y1,z1, x0,y1,z0, r,g,b,a);
        // North Face
        face(buffer,matrix, x1,y1,z0, x1,y0,z0, x0,y0,z0, x0,y1,z0, r,g,b,a);
        // Bottom Face
        face(buffer,matrix, x0,y0,z1, x0,y0,z0, x1,y0,z0, x1,y0,z1, r,g,b,a);
        // East Face
        face(buffer,matrix, x1,y0,z1, x1,y0,z0, x1,y1,z0, x1,y1,z1, r,g,b,a);
        // Top Face
        face(buffer,matrix, x1,y1,z1, x1,y1,z0, x0,y1,z0, x0,y1,z1, r,g,b,a);
        // South Face
        face(buffer,matrix, x0,y1,z1, x0,y0,z1, x1,y0,z1, x1,y1,z1, r,g,b,a);

        /**
         * idk
         * // Bottom Face
         * triangle(buffer, m, x1,y0,z0, x0,y0,z0, x0,y0,z1, 1,0,0,a);
         * triangle(buffer, m, x1,y0,z0, x1,y0,z1, x0,y0,z1, 0,1,0,a);
         *
         * // West Face
         * triangle(buffer, m, x0,y0,z0, x0,y1,z0, x0,y1,z1, 0,0,1,a);
         * triangle(buffer, m, x0,y0,z0, x0,y0,z1, x0,y1,z1, 1,1,0,a);
         *
         * // North Face
         * triangle(buffer, m, x1,y0,z0, x1,y1,z0, x0,y1,z0, 1,0,1,a);
         * triangle(buffer, m, x1,y0,z0, x0,y0,z0, x0,y1,z0, 0,1,1,a);
         *
         * // East Face
         * triangle(buffer, m, x1,y0,z1, x1,y1,z1, x1,y1,z0, 0,0,0,a);
         * triangle(buffer, m, x1,y0,z1, x1,y0,z0, x1,y1,z0, 1,1,1,a);
         *
         * // South Face
         * triangle(buffer, m, x0,y0,z1, x0,y1,z1, x1,y1,z1, 0.8f,0.3f,0.6f,a);
         * triangle(buffer, m, x0,y0,z1, x1,y0,z1, x1,y1,z1, 0.4f,0.4f,0.1f,a);
         *
         * // Top Face
         * triangle(buffer, m, x0,y1,z0, x1,y1,z0, x1,y1,z1, 0.3f,0.3f,0.7f,a);
         * triangle(buffer, m, x0,y1,z0, x0,y1,z1, x1,y1,z1, 0.5f,0.7f,0.2f,a);
         */
    }
    default void drawWiredBox(VertexConsumer buffer,Matrix4f matrix, float x0,float y0,float z0,float x1,float y1,float z1, float r, float g, float b, float a) {
        // bottom
        lineVertex(buffer, matrix, x0, y0, z0, x1, y0, z0, r, g, b, a);
        lineVertex(buffer, matrix, x1, y0, z0, x1, y0, z1, r, g, b, a);
        lineVertex(buffer, matrix, x1, y0, z1, x0, y0, z1, r, g, b, a);
        lineVertex(buffer, matrix, x0, y0, z1, x0, y0, z0, r, g, b, a);

        // top
        lineVertex(buffer, matrix, x0, y1, z0, x1, y1, z0, r, g, b, a);
        lineVertex(buffer, matrix, x1, y1, z0, x1, y1, z1, r, g, b, a);
        lineVertex(buffer, matrix, x1, y1, z1, x0, y1, z1, r, g, b, a);
        lineVertex(buffer, matrix, x0, y1, z1, x0, y1, z0, r, g, b, a);

        // vertical
        lineVertex(buffer, matrix, x0, y0, z0, x0, y1, z0, r, g, b, a);
        lineVertex(buffer, matrix, x1, y0, z0, x1, y1, z0, r, g, b, a);
        lineVertex(buffer, matrix, x1, y0, z1, x1, y1, z1, r, g, b, a);
        lineVertex(buffer, matrix, x0, y0, z1, x0, y1, z1, r, g, b, a);
    }

    default void face(VertexConsumer buffer,Matrix4f matrix, float x1,float y1,float z1,float x2,float y2,float z2,float x3,float y3,float z3,float x4,float y4,float z4, float r,float g,float b,float a) {
        vertex(buffer,matrix, x1,y1,z1, r,g,b,a);
        vertex(buffer,matrix, x2,y2,z2, r,g,b,a);
        vertex(buffer,matrix, x3,y3,z3, r,g,b,a);
        vertex(buffer,matrix, x4,y4,z4, r,g,b,a);
    }
    default void lineVertex(VertexConsumer buffer,Matrix4f matrix, float x0,float y0,float z0,float x1,float y1,float z1, float r,float g,float b,float a) {
        // Coord 1
        buffer.addVertex(matrix, x0,y0,z0).setColor(r,g,b,a);
        // Coord 2
        buffer.addVertex(matrix, x1,y1,z1).setColor(r,g,b,a);
    }
    default void vertex(VertexConsumer buffer,Matrix4f matrix, float x,float y,float z, float r,float g,float b,float a) {
        buffer.addVertex(matrix, x,y,z).setColor(r,g,b,a);
    }
}
