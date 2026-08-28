package com.ozthe1st.sas.util;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;

public class TeleportationUtils {
    public static void modTeleportToWithTicket(Entity pEntity, double pX, double pY, double pZ) {
        if (pEntity.level() instanceof ServerLevel) {
            ChunkPos chunkpos = new ChunkPos(BlockPos.containing(pX, pY, pZ));
            ((ServerLevel)pEntity.level()).getChunkSource().addRegionTicket(TicketType.POST_TELEPORT, chunkpos, 0, pEntity.getId());
            pEntity.level().getChunk(chunkpos.x, chunkpos.z);
            pEntity.teleportTo(pX, pY, pZ);
        }
    }
}
