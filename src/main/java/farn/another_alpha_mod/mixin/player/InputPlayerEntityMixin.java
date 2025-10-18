package farn.another_alpha_mod.mixin.player;

import farn.another_alpha_mod.AnotherAlphaMod;
import farn.another_alpha_mod.sub_mod.CommandsHandler;
import net.minecraft.client.entity.living.player.InputPlayerEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Session;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Locale;

@Mixin(InputPlayerEntity.class)
public abstract class InputPlayerEntityMixin {

	InputPlayerEntity inputPlayer = (InputPlayerEntity) (Object) this;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void onInit(Minecraft minecraft, World world, Session session, CallbackInfo ci) {
		if (session != null && session.username != null) {
			inputPlayer.skin = AnotherAlphaMod.skinLink + session.username + (AnotherAlphaMod.appendPng ? ".png" : "");
			AnotherAlphaMod.mc.worldRenderer.onEntityAdded(inputPlayer);
		}
	}

	@Inject(method ="sendChat", at = @At("HEAD"))
	public void sendCommand(String content, CallbackInfo ci) {
		CommandsHandler.executeCommands(content, inputPlayer);
	}
}
