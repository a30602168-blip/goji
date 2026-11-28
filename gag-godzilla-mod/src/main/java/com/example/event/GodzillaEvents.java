package com.example.event;

import com.example.entity.Godzilla;
import com.example.entity.GodzillaSettings;
import com.example.entity.ModEntities;
import java.util.List;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.levelgen.Heightmap;

/** Zufälliges Auftauchen aus dem Meer und Hilfsfunktionen zum Spawnen. */
public final class GodzillaEvents {
	private static int timer;

	private GodzillaEvents() {
	}

	public static void init() {
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			GodzillaAlert.tick(server);
			if (!GodzillaSettings.randomArrivals || ++timer < 1200) {
				return; // nur einmal pro Minute würfeln
			}
			timer = 0;
			ServerLevel overworld = server.overworld();
			List<ServerPlayer> players = overworld.players();
			if (players.isEmpty() || overworld.getRandom().nextInt(25) != 0) {
				return;
			}
			if (!findGodzillas(overworld).isEmpty()) {
				return;
			}
			ServerPlayer p = players.get(overworld.getRandom().nextInt(players.size()));
			arriveFromSea(overworld, p.blockPosition());
		});
	}

	public static List<? extends Godzilla> findGodzillas(ServerLevel level) {
		return level.getEntities(EntityTypeTest.forClass(Godzilla.class), g -> true);
	}

	public static Godzilla spawn(ServerLevel level, double x, double y, double z, float yaw, boolean emerging) {
		Godzilla g = new Godzilla(ModEntities.GODZILLA, level);
		g.setPos(x, y, z);
		g.setYRot(yaw);
		g.yBodyRot = yaw;
		g.setYHeadRot(yaw);
		g.setEmerging(emerging);
		level.addFreshEntity(g);
		return g;
	}

	/** Sucht tiefes Wasser 90-150 Blöcke entfernt, löst die Warnung aus und lässt Godzilla auftauchen. */
	public static boolean arriveFromSea(ServerLevel level, BlockPos around) {
		RandomSource rnd = level.getRandom();
		for (int i = 0; i < 60; i++) {
			double a = rnd.nextDouble() * Math.PI * 2.0;
			double d = 90.0 + rnd.nextDouble() * 60.0;
			int x = around.getX() + (int) (Math.cos(a) * d);
			int z = around.getZ() + (int) (Math.sin(a) * d);
			if (!level.hasChunkAt(new BlockPos(x, 64, z))) {
				continue;
			}
			int surface = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
			int floor = level.getHeight(Heightmap.Types.OCEAN_FLOOR, x, z);
			if (surface - floor < 12 || !level.getFluidState(new BlockPos(x, surface - 1, z)).is(FluidTags.WATER)) {
				continue;
			}
			float yaw = (float) (Math.atan2(around.getZ() - z, around.getX() - x) * (180.0 / Math.PI)) - 90.0F;
			GodzillaAlert.trigger(level.getServer());
			spawn(level, x + 0.5, floor, z + 0.5, yaw, true);
			return true;
		}
		return false;
	}
}
