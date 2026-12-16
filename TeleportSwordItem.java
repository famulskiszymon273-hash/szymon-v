package com.example.magicswords.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Co 30 sekund trafienie tym mieczem teleportuje atakującego tuż za przeciwnika
 * (błyskawiczny "blink strike").
 */
public class TeleportSwordItem extends SwordItem {

    private static final long COOLDOWN_TICKS = 30 * 20L; // 30 sekund

    private final Map<UUID, Long> lastTeleportTick = new HashMap<>();

    public TeleportSwordItem(Tier tier, Item.Properties properties) {
        super(tier, properties);
    }

    public void onHit(LivingEntity attacker, LivingEntity target, Level level) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        long now = serverLevel.getGameTime();
        Long last = lastTeleportTick.get(attacker.getUUID());
        if (last != null && now - last < COOLDOWN_TICKS) {
            return;
        }
        lastTeleportTick.put(attacker.getUUID(), now);

        double angle = Math.toRadians(target.getYRot());
        double behindX = target.getX() - Math.sin(angle) * 1.5;
        double behindZ = target.getZ() + Math.cos(angle) * 1.5;

        attacker.teleportTo(behindX, target.getY(), behindZ);
        serverLevel.sendParticles(
                net.minecraft.core.particles.ParticleTypes.PORTAL,
                behindX, target.getY() + 1.0, behindZ,
                30, 0.3, 0.5, 0.3, 0.05);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.magicswords.teleport_sword.tooltip"));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
