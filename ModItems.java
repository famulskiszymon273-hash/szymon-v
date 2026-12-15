package pl.swordsmod;

import java.util.List;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemLore;

public class ModItems {
	public static final Item THUNDER_SWORD = register("thunder_sword", ToolMaterial.DIAMOND);
	public static final Item REAPER_SWORD = register("reaper_sword", ToolMaterial.NETHERITE);
	public static final Item DETONATOR_SWORD = register("detonator_sword", ToolMaterial.DIAMOND);

	private static Item register(String name, ToolMaterial material) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SwordsMod.id(name));
		String descKey = "item.swordsmod." + name + ".desc";
		String descKey2 = descKey + "2";

		Item.Properties props = new Item.Properties()
				.setId(key)
				.sword(material, 3.0f, -2.4f)
				.rarity(Rarity.EPIC)
				.component(DataComponents.LORE, new ItemLore(List.of(
						Component.translatable(descKey).withStyle(ChatFormatting.GRAY),
						Component.translatable(descKey2).withStyle(ChatFormatting.DARK_GRAY))));

		return Registry.register(BuiltInRegistries.ITEM, key, new Item(props));
	}

	public static void initialize() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
			entries.accept(THUNDER_SWORD);
			entries.accept(REAPER_SWORD);
			entries.accept(DETONATOR_SWORD);
		});
	}
}
