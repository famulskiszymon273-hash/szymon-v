package pl.swordsmod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public class SwordEvents {
	private static final long LIGHTNING_COOLDOWN_TICKS = 40L * 20L;  // 40 sekund
	private static final long TNT_COOLDOWN_TICKS = 2L * 60L * 20L;   // 2 minuty
	private static final int TNT_COUNT = 10;

	// Cooldowny liczone osobno dla każdego gracza (UUID atakującego) -> tick, kiedy wolno znów użyć.
	private static final Map<UUID, Long> LIGHTNING_READY = new HashMap<>();
	private static final Map<UUID, Long> TNT_READY = new HashMap<>();

	public static void initialize() {
		AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
			if (!(level instanceof ServerLevel serverLevel)) return InteractionResult.PASS;
			if (!(player instanceof ServerPlayer attacker)) return InteractionResult.PASS;
			if (!(entity instanceof ServerPlayer victim)) return InteractionResult.PASS;

			ItemStack held = attacker.getMainHandItem();
			long now = serverLevel.getGameTime();
			UUID id = attacker.getUUID();

			if (held.is(ModItems.THUNDER_SWORD)) {
				if (now >= LIGHTNING_READY.getOrDefault(id, 0L)) {
					LIGHTNING_READY.put(id, now + LIGHTNING_COOLDOWN_TICKS);
					LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);
					if (bolt != null) {
						bolt.setPos(victim.getX(), victim.getY(), victim.getZ());
						serverLevel.addFreshEntity(bolt);
					}
				}
			} else if (held.is(ModItems.DETONATOR_SWORD)) {
				if (now >= TNT_READY.getOrDefault(id, 0L)) {
					TNT_READY.put(id, now + TNT_COOLDOWN_TICKS);
					for (int i = 0; i < TNT_COUNT; i++) {
						double dx = (serverLevel.getRandom().nextDouble() - 0.5) * 4.0;
						double dz = (serverLevel.getRandom().nextDouble() - 0.5) * 4.0;
						PrimedTnt tnt = new PrimedTnt(serverLevel, victim.getX() + dx, victim.getY() + 0.5, victim.getZ() + dz, attacker);
						serverLevel.addFreshEntity(tnt);
					}
				}
			}
			return InteractionResult.PASS;
		});

		// Miecz Żniwiarza: każde zabójstwo = +1 poziom Ostrości.
		ServerLivingEntityEvents.AFTER_DEATH.register((dead, source) -> {
			if (!(source.getEntity() instanceof ServerPlayer killer)) return;
			ItemStack held = killer.getMainHandItem();
			if (!held.is(ModItems.REAPER_SWORD)) return;

			Holder<Enchantment> sharpness = killer.registryAccess()
					.lookupOrThrow(Registries.ENCHANTMENT)
					.getOrThrow(Enchantments.SHARPNESS);
			int level = EnchantmentHelper.getItemEnchantmentLevel(sharpness, held);
			held.enchant(sharpness, level + 1);
		});
	}
}
