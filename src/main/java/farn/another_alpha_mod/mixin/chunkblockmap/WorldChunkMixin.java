package farn.another_alpha_mod.mixin.chunkblockmap;

import farn.another_alpha_mod.sub_mod.ChunkBlockMap;
import farn.another_alpha_mod.unique_getter.ChunkBlockMapGetter;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(WorldChunk.class)
public class WorldChunkMixin implements ChunkBlockMapGetter {

	@Shadow
	public byte[] blockIds;

	@Unique
	public void readChunkBlock() {
		ChunkBlockMap.readBlock(this.blockIds);
	}
}
