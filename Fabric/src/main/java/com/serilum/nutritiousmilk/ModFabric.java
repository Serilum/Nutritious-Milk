package com.serilum.nutritiousmilk;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.collective.fabric.callbacks.CollectiveItemEvents;
import com.serilum.nutritiousmilk.events.MilkEvent;
import com.serilum.nutritiousmilk.util.Reference;
import net.fabricmc.api.ModInitializer;

public class ModFabric implements ModInitializer {
	
	@Override
	public void onInitialize() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		setGlobalConstants();
		ModCommon.init();

		loadEvents();

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadEvents() {
		CollectiveItemEvents.ON_ITEM_USE_FINISHED.register((player, usedItem, newItem, hand) -> {
			MilkEvent.onDrink(player, usedItem, newItem, hand);
			return null;
		});
	}

	private static void setGlobalConstants() {

	}
}
