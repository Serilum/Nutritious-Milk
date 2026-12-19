package com.serilum.nutritiousmilk.events;

import com.natamus.collective.functions.ItemFunctions;
import com.serilum.nutritiousmilk.config.ConfigHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodConstants;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class MilkEvent {
	public static void onDrink(Player player, ItemStack usedItem) {
		Level level = player.level();
		if (level.isClientSide()) {
			return;
		}

		Item item = usedItem.getItem();
		String itemId = ItemFunctions.getItemId(level, item);
		if (item.equals(Items.MILK_BUCKET) || itemId.contains("milk_bucket")) {
			FoodData foodData = player.getFoodData();

			int foodLevel = Math.min(foodData.getFoodLevel() + ConfigHandler.hungerLevelIncrease, FoodConstants.MAX_FOOD);
			float saturationLevel = Math.min(foodData.getSaturationLevel() + (float)ConfigHandler.saturationLevelIncrease, (float)foodLevel);

			foodData.setFoodLevel(foodLevel);
			foodData.setSaturation(saturationLevel);
		}
	}
}
