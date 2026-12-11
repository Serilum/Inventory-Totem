package com.serilum.inventorytotem.util;

import com.serilum.collective.functions.ItemFunctions;
import com.serilum.inventorytotem.data.Variables;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DeathProtection;
import net.minecraft.world.level.Level;

public class Util {
	public static boolean isTotem(Level level, ItemStack itemStack) {
		if (itemStack.has(DataComponents.DEATH_PROTECTION)) {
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

	public static DeathProtection getDeathProtection(ItemStack totemStack) {
		if (totemStack.has(DataComponents.DEATH_PROTECTION)) {
			return totemStack.get(DataComponents.DEATH_PROTECTION);
		}

		return DeathProtection.TOTEM_OF_UNDYING;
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
