package com.serilum.inventorytotem.events;

import com.serilum.inventorytotem.util.Util;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gameevent.GameEvent;

public class TotemEvent {
	public static boolean allowPlayerDeath (ServerLevel level, ServerPlayer player, DamageSource damageSource) {
		if (damageSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
			return true;
		}

		if (Util.isHoldingTotem(player)) {
			return true;
		}

		ItemStack totemStack = Util.getInventoryTotem(player);
		if (totemStack == null) {
			return true;
		}

		player.awardStat(Stats.ITEM_USED.get(totemStack.getItem()));
		CriteriaTriggers.USED_TOTEM.trigger(player, totemStack);
		totemStack.causeUseVibration(player, GameEvent.ITEM_INTERACT_FINISH);

		player.setHealth(1.0F);
		Util.getDeathProtection(totemStack).applyEffects(totemStack, player);
		level.broadcastEntityEvent(player, (byte)35);
		Util.useUpTotem(totemStack);
		return false;
	}
}
