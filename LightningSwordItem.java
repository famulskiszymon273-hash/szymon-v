package com.example.magicswords.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.TooltipContext;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Co 10 sekund trafienie tym mieczem wywołuje uderzenie pioruna w przeciwnika.
 * Odliczanie (cooldown) jest liczone osobno dla każdego gracza, który trzyma ten miecz.
 */
public class LightningSwordItem extends SwordItem {

    private static final long COOLDOWN_TICKS = 10 * 20L; // 10 sekund = 200 ticków

    private final Map<UUID, Long> lastStrikeTick = new HashMap<>();

    public LightningSwordItem(Tier tier, Item.Properties properties) {
        super(tier, properties);
    }

    public void onHit(LivingEntity attacker, LivingEntity target, Level level) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        long now = serverLevel.getGameTime();
        Long last = lastStrikeTick.get(attacker.getUUID());
        if (last != null && now - last < COOLDOWN_TICKS) {
            return; // jeszcze w trakcie odliczania
        }
        lastStrikeTick.put(attacker.getUUID(), now);

        BlockPos pos = target.blockPosition();
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(serverLevel);
        if (bolt != null) {
            bolt.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
            if (attacker instanceof ServerPlayer serverPlayer) {
                bolt.setCause(serverPlayer);
            }
            serverLevel.addFreshEntity(bolt);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.magicswords.lightning_sword.tooltip"));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
