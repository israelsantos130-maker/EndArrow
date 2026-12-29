package dev.flechaender;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class FlechaEnderMod implements ModInitializer {
	public static final String MOD_ID = "flecha_ender";

	private static final ResourceKey<Item> FLECHA_KEY = ResourceKey.create(
			Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "flecha_do_ender"));

	// É uma flecha comum para o jogo; o teleporte fica no AbstractArrowMixin.
	public static final Item FLECHA_DO_ENDER = new ArrowItem(new Item.Properties().setId(FLECHA_KEY));

	@Override
	public void onInitialize() {
		Registry.register(BuiltInRegistries.ITEM, FLECHA_KEY, FLECHA_DO_ENDER);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
				.register(output -> output.accept(FLECHA_DO_ENDER));
	}
}
