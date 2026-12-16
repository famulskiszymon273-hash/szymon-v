package com.example.magicswords;

import com.example.magicswords.item.LightningSwordItem;
import com.example.magicswords.item.TeleportSwordItem;
import com.example.magicswords.item.TntSwordItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;

public class MagicSwordsMod implements ModInitializer {

    public static final String MOD_ID = "magicswords";

    // Three custom swords. Tiers.NETHERITE is just a base stat line (damage/durability);
    // the real behaviour lives in each item's onHit() method below.
    public static final LightningSwordItem LIGHTNING_SWORD = new LightningSwordItem(
            Tiers.DIAMOND, new Item.Properties());

    public static final TntSwordItem TNT_SWORD = new TntSwordItem(
            Tiers.IRON, new Item.Properties());

    public static final TeleportSwordItem TELEPORT_SWORD = new TeleportSwordItem(
            Tiers.NETHERITE, new Item.Properties());

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Register the items in the game's item registry.
        registerItem("lightning_sword", LIGHTNING_SWORD);
        registerItem("tnt_sword", TNT_SWORD);
        registerItem("teleport_sword", TELEPORT_SWORD);

        // Make all three swords show up in the Creative inventory, in the Combat tab.
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(LIGHTNING_SWORD);
            entries.accept(TNT_SWORD);
            entries.accept(TELEPORT_SWORD);
        });

        // Hook every one of our swords into the "player hits an entity" event, so each
        // sword's special ability can trigger (subject to its own cooldown) on a melee hit.
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClientSide) {
                return InteractionResult.PASS;
            }
            var stack = player.getItemInHand(hand);
            if (stack.getItem() instanceof LightningSwordItem sword && entity instanceof net.minecraft.world.entity.LivingEntity target) {
                sword.onHit(player, target, (Level) world);
            } else if (stack.getItem() instanceof TntSwordItem sword && entity instanceof net.minecraft.world.entity.LivingEntity target) {
                sword.onHit(player, target, (Level) world);
            } else if (stack.getItem() instanceof TeleportSwordItem sword && entity instanceof net.minecraft.world.entity.LivingEntity target) {
                sword.onHit(player, target, (Level) world);
            }
            return InteractionResult.PASS;
        });
    }

    private static void registerItem(String path, Item item) {
        net.minecraft.core.Registry.register(BuiltInRegistries.ITEM, id(path), item);
    }
}
