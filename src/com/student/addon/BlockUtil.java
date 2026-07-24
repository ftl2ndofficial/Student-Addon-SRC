package com.student.addon;

import java.util.Objects;
import java.util.stream.Stream;
import meteordevelopment.meteorclient.MeteorClient;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.RespawnAnchorBlock;

/* JADX INFO: compiled from: BlockUtil.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BlockUtil.class */
public final class BlockUtil {
    

    

    

    public static Stream<WorldChunk> xn() {
        int a = Math.max(2, MeteorClient.mc.options.getClampedViewDistance()) + 3L;
        int b = (a * 2) + 1L;
        ChunkPos c = MeteorClient.mc.player.getChunkPos();
        ChunkPos d = new ChunkPos(c.x - a, c.z - a);
        ChunkPos e = new ChunkPos(c.x + a, c.z + a);
        return Stream.iterate(d, pos -> {
            int d2 = pos.x;
            int e2 = pos.z;
            int d3 = d3;
            if (d3 > e.x) {
                d3 = d.x;
                e2++;
            }
            if (e2 > e.z) {
                throw new IllegalStateException("Stream limit didn't work.");
            }
            return new ChunkPos(d3, e2);
        }).limit(((long) b) * ((long) b)).filter(c2 -> {
            return MeteorClient.mc.world.isChunkLoaded(c2.x, c2.z);
        }).map(c3 -> {
            return MeteorClient.mc.world.getChunk(c3.x, c3.z);
        }).filter((v0) -> {
            return Objects.nonNull(v0);
        });
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public static boolean xo(BlockPos blockPos, Block block) {
        return MeteorClient.mc.world.getBlockState(blockPos).getBlock() == block ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    public static boolean xp(BlockPos blockPos) {
        return (!xo(blockPos, Blocks.RESPAWN_ANCHOR) || ((Integer) MeteorClient.mc.world.getBlockState(blockPos).get(RespawnAnchorBlock.CHARGES)).intValue() == 0) ? 0: 1;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    public static boolean xq(BlockPos blockPos) {
        return (xo(blockPos, Blocks.RESPAWN_ANCHOR) && ((Integer) MeteorClient.mc.world.getBlockState(blockPos).get(RespawnAnchorBlock.CHARGES)).intValue() == 0) ? 1: 0;
    }

    public static void xr(BlockHitResult blockHitResult, boolean shouldSwingHand) {
        ActionResult c = MeteorClient.mc.interactionManager.interactBlock(MeteorClient.mc.player, Hand.MAIN_HAND, blockHitResult);
        if (c.isAccepted() && shouldSwingHand) {
            MeteorClient.mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
