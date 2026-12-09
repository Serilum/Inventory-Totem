package com.serilum.inventorytotem.util;

import com.natamus.collective.functions.ItemFunctions;
import com.serilum.inventorytotem.data.Variables;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Util {
	public static boolean isTotem(Level level, ItemStack itemStack) {
		if (itemStack.is(Items.TOTEM_OF_UNDYING)) {
			return true;
		}

		return Variables.moddedTotemIds.contains(ItemFunctions.getItemId(level, itemStack.getItem()));
	}

	public static boolean isHoldingTotem(Player player) {
		Level level = player.level();
		return isTotem(level, player.getMainHandItem()) || isTotem(level, player.getOffhandItem());
	}

	public static ItemStack getInventoryTotem(Player player) {
		Level level = player.level();
		Inventory inventory = player.getInventory();

		for (int i = 0; i < inventory.getContainerSize(); i++) {
			ItemStack itemStack = inventory.getItem(i);
			if (isTotem(level, itemStack)) {
				return itemStack;
			}
		}

		return null;
	}

	public static void useUpTotem(ItemStack totemStack) {
		if (!totemStack.isDamageableItem()) {
			totemStack.shrink(1);
			return;
		}

		totemStack.setDamageValue(totemStack.getDamageValue() + 1);
		if (totemStack.getDamageValue() >= totemStack.getMaxDamage()) {
			totemStack.shrink(1);
		}
	}
}
