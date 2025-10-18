package farn.another_alpha_mod.sub_mod;

import net.minecraft.block.Block;

public class ChunkBlockMap {
	private static byte[] blocks = new byte[256];

	public static void readBlock(byte[] b0) {
		for(int i1 = 0; i1 < b0.length; ++i1) {
			b0[i1] = blocks[b0[i1] & 255];
		}

	}

	static {
		try {
			for(int i0 = 0; i0 < 256; ++i0) {
				byte b1 = (byte)i0;
				if(b1 != 0 && Block.BY_ID[b1 & 255] == null) {
					b1 = 0;
				}

				blocks[i0] = b1;
			}
		} catch (Exception exception2) {
			exception2.printStackTrace();
		}

	}
}
