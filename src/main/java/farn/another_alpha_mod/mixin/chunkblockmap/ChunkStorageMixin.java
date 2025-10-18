package farn.another_alpha_mod.mixin.chunkblockmap;

import farn.another_alpha_mod.unique_getter.ChunkBlockMapGetter;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.storage.AlphaChunkStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AlphaChunkStorage.class)
public class ChunkStorageMixin {

	@Inject(
		method = "loadChunk",
		at = @At("RETURN"),
		cancellable = true
	)
	private void onLoadChunkReturn(World world, int chunkX, int chunkZ, CallbackInfoReturnable<WorldChunk> cir) {
		WorldChunk chunk = cir.getReturnValue();

		if (chunk != null) {
			((ChunkBlockMapGetter)chunk).readChunkBlock();
		}
	}
}
