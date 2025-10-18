package io.github.niterux.mcpatcherfabric.mixin.hdtextures;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.pclewis.mcpatcher.mod.TileSize;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.BlockRenderer;
import net.minecraft.client.render.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.annotation.Target;

@Mixin(value = HeldItemRenderer.class, priority = 900)
public class HeldItemRendererMixin {

	@Shadow
	private BlockRenderer blockRenderer;

	@Shadow
	private Minecraft minecraft;

	@Overwrite
	public void render(ItemStack itemStack) {
		GL11.glPushMatrix();
		if (itemStack.itemId < 256 && BlockRenderer.isGui3D(Block.BY_ID[itemStack.itemId].getRenderType())) {
			GL11.glBindTexture(3553, this.minecraft.textureManager.load("/terrain.png"));
			this.blockRenderer.render(Block.BY_ID[itemStack.itemId]);
		} else {
			if (itemStack.itemId < 256) {
				GL11.glBindTexture(3553, this.minecraft.textureManager.load("/terrain.png"));
			} else {
				GL11.glBindTexture(3553, this.minecraft.textureManager.load("/gui/items.png"));
			}

			BufferBuilder bufferBuilder = BufferBuilder.INSTANCE;
			float f = ((float)(itemStack.getSprite() % 16 * TileSize.int_size) + 0.0F) / TileSize.float_size16;
			float g = ((float)(itemStack.getSprite() % 16 * TileSize.int_size) + TileSize.float_sizeMinus0_01) / TileSize.float_size16;
			float h = ((float)(itemStack.getSprite() / 16 * TileSize.int_size) + 0.0F) / TileSize.float_size16;
			float i6 = ((float)(itemStack.getSprite() / 16 * TileSize.int_size) + TileSize.float_sizeMinus0_01) / TileSize.float_size16;
			float j = 1.0F;
			float k = 0.0F;
			float l = 0.3F;
			GL11.glEnable(32826);
			GL11.glTranslatef(-k, -l, 0.0F);
			float m = 1.5F;
			GL11.glScalef(m, m, m);
			GL11.glRotatef(50.0F, 0.0F, 1.0F, 0.0F);
			GL11.glRotatef(335.0F, 0.0F, 0.0F, 1.0F);
			GL11.glTranslatef(-0.9375F, -0.0625F, 0.0F);
			float n = 0.0625F;
			bufferBuilder.start();
			bufferBuilder.normal(0.0F, 0.0F, 1.0F);
			bufferBuilder.vertex((double)0.0F, (double)0.0F, (double)0.0F, (double)g, (double)i6);
			bufferBuilder.vertex((double)j, (double)0.0F, (double)0.0F, (double)f, (double)i6);
			bufferBuilder.vertex((double)j, (double)1.0F, (double)0.0F, (double)f, (double)h);
			bufferBuilder.vertex((double)0.0F, (double)1.0F, (double)0.0F, (double)g, (double)h);
			bufferBuilder.end();
			bufferBuilder.start();
			bufferBuilder.normal(0.0F, 0.0F, -1.0F);
			bufferBuilder.vertex((double)0.0F, (double)1.0F, (double)(0.0F - n), (double)g, (double)h);
			bufferBuilder.vertex((double)j, (double)1.0F, (double)(0.0F - n), (double)f, (double)h);
			bufferBuilder.vertex((double)j, (double)0.0F, (double)(0.0F - n), (double)f, (double)i6);
			bufferBuilder.vertex((double)0.0F, (double)0.0F, (double)(0.0F - n), (double)g, (double)i6);
			bufferBuilder.end();
			bufferBuilder.start();
			bufferBuilder.normal(-1.0F, 0.0F, 0.0F);

			for(int i12 = 0; i12 < TileSize.int_size; ++i12) {
				float o = (float)i12 / TileSize.float_size;
				float s = g + (f - g) * o - TileSize.float_texNudge;
				float w = j * o;
				bufferBuilder.vertex((double)w, (double)0.0F, (double)(0.0F - n), (double)s, (double)i6);
				bufferBuilder.vertex((double)w, (double)0.0F, (double)0.0F, (double)s, (double)i6);
				bufferBuilder.vertex((double)w, (double)1.0F, (double)0.0F, (double)s, (double)h);
				bufferBuilder.vertex((double)w, (double)1.0F, (double)(0.0F - n), (double)s, (double)h);
			}

			bufferBuilder.end();
			bufferBuilder.start();
			bufferBuilder.normal(1.0F, 0.0F, 0.0F);

			for(int var16 = 0; var16 < TileSize.int_size; ++var16) {
				float p = (float)var16 / TileSize.float_size;
				float t = g + (f - g) * p - TileSize.float_texNudge;
				float x = j * p + TileSize.float_reciprocal;
				bufferBuilder.vertex((double)x, (double)1.0F, (double)(0.0F - n), (double)t, (double)h);
				bufferBuilder.vertex((double)x, (double)1.0F, (double)0.0F, (double)t, (double)h);
				bufferBuilder.vertex((double)x, (double)0.0F, (double)0.0F, (double)t, (double)i6);
				bufferBuilder.vertex((double)x, (double)0.0F, (double)(0.0F - n), (double)t, (double)i6);
			}

			bufferBuilder.end();
			bufferBuilder.start();
			bufferBuilder.normal(0.0F, 1.0F, 0.0F);

			for(int var17 = 0; var17 < TileSize.int_size; ++var17) {
				float q = (float)var17 / TileSize.float_size;
				float u = i6 + (h - i6) * q - TileSize.float_texNudge;
				float y = j * q + TileSize.float_reciprocal;
				bufferBuilder.vertex((double)0.0F, (double)y, (double)0.0F, (double)g, (double)u);
				bufferBuilder.vertex((double)j, (double)y, (double)0.0F, (double)f, (double)u);
				bufferBuilder.vertex((double)j, (double)y, (double)(0.0F - n), (double)f, (double)u);
				bufferBuilder.vertex((double)0.0F, (double)y, (double)(0.0F - n), (double)g, (double)u);
			}

			bufferBuilder.end();
			bufferBuilder.start();
			bufferBuilder.normal(0.0F, -1.0F, 0.0F);

			for(int var18 = 0; var18 < TileSize.int_size; ++var18) {
				float r = (float)var18 / TileSize.float_size;
				float v = i6 + (h - i6) * r - TileSize.float_texNudge;
				float z = j * r;
				bufferBuilder.vertex((double)j, (double)z, (double)0.0F, (double)f, (double)v);
				bufferBuilder.vertex((double)0.0F, (double)z, (double)0.0F, (double)g, (double)v);
				bufferBuilder.vertex((double)0.0F, (double)z, (double)(0.0F - n), (double)g, (double)v);
				bufferBuilder.vertex((double)j, (double)z, (double)(0.0F - n), (double)f, (double)v);
			}

			bufferBuilder.end();
			GL11.glDisable(32826);
		}

		GL11.glPopMatrix();
	}
}
