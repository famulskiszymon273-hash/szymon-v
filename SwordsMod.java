package pl.swordsmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class SwordsMod implements ModInitializer {
	public static final String MOD_ID = "swordsmod";

	@Override
	public void onInitialize() {
		ModItems.initialize();
		SwordEvents.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
