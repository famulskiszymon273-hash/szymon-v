package com.example.magicswords.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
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
 * Co 40 sekund trafienie tym mieczem tworzy 10 podpalonych bloków TNT wokół przeciwnika.
 */
public class TntSwordItem extends SwordItem {

    private static final long COOLDOWN_TICKS = 40 * 20L; // 40 sekund
    private static final int TNT_COUNT = 10;
    private static final int FUSE_TICKS = 50; // 2.5 sekundy do wybuchu

    private final Map<UUID, Long> lastUseTick = new HashMap<>();

    public TntSwordItem(Tier tier, Item.Properties properties) {
        super(tier, properties);
    }

    public void onHit(LivingEntity attacker, LivingEntity target, Level level) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        long now = serverLevel.getGameTime();
        Long last = lastUseTick.get(attacker.getUUID());
        if (last != null && now - last < COOLDOWN_TICKS) {
            return;
        }
        lastUseTick.put(attacker.getUUID(), now);

        for (int i = 0; i < TNT_COUNT; i++) {
            double offsetX = (serverLevel.random.nextDouble() - 0.5) * 3.0;
            double offsetZ = (serverLevel.random.nextDouble() - 0.5) * 3.0;
            PrimedTnt tnt = new PrimedTnt(serverLevel,
                    target.getX() + offsetX,
                    target.getY(),
                    target.getZ() + offsetZ,
                    attacker instanceof net.minecraft.world.entity.LivingEntity le ? le : null);
            tnt.setFuse(FUSE_TICKS);
            serverLevel.addFreshEntity(tnt);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.magicswords.tnt_sword.tooltip"));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
