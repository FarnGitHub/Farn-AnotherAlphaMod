package farn.another_alpha_mod.mixin.convenient_inventory;

import net.minecraft.client.gui.screen.inventory.menu.ChestScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChestScreen.class)
public interface ChestScreenAccessor {

	@Accessor("rows")
	int getRow();
}
