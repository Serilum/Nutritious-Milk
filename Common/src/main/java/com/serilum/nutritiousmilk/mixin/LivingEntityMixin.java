package com.serilum.nutritiousmilk.mixin;

import com.serilum.nutritiousmilk.events.MilkEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntity.class, priority = 1001)
public abstract class LivingEntityMixin {
	@Shadow protected ItemStack useItem;

	@Inject(method = "completeUsingItem()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"))
	public void completeUsingItem(CallbackInfo ci) {
		LivingEntity livingEntity = (LivingEntity)(Object)this;
		if (!(livingEntity instanceof Player player)) {
			return;
		}

		MilkEvent.onDrink(player, useItem);
	}
}
