package com.serilum.inventorytotem.mixin;

import com.serilum.inventorytotem.util.Util;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientPacketListener.class, priority = 1001)
public class ClientPacketListenerMixin {
	@Inject(method = "findTotem(Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/item/ItemStack;", at = @At(value = "TAIL"), cancellable = true)
	private static void findTotem(Player player, CallbackInfoReturnable<ItemStack> cir) {
		ItemStack totemStack = Util.getInventoryTotem(player);
		if (totemStack != null) {
			cir.setReturnValue(totemStack);
		}
	}
}
