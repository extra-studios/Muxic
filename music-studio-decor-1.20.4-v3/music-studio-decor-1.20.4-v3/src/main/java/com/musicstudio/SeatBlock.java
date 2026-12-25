package com.musicstudio;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/** A studio block you can right-click to sit on. */
public class SeatBlock extends StudioBlock {
    private final double height;

    public SeatBlock(Properties properties, double height, double x1, double y1, double z1, double x2, double y2, double z2) {
        super(properties, x1, y1, z1, x2, y2, z2);
        this.height = height / 16;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (player.isPassenger() || player.isShiftKeyDown()
                || !level.getEntitiesOfClass(Seat.class, new AABB(pos)).isEmpty()) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            Seat seat = new Seat(MusicStudio.SEAT, level);
            seat.setPos(pos.getX() + 0.5, pos.getY() + height, pos.getZ() + 0.5);
            level.addFreshEntity(seat);
            player.startRiding(seat);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** Invisible entity the player rides. It removes itself once nobody is sitting. */
    public static class Seat extends Entity {
        public Seat(EntityType<?> type, Level level) {
            super(type, level);
            noPhysics = true;
        }

        @Override
        public void tick() {
            super.tick();
            if (!level().isClientSide && (getPassengers().isEmpty()
                    || !(level().getBlockState(blockPosition()).getBlock() instanceof SeatBlock))) {
                discard();
            }
        }

        @Override
        public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
            return new Vec3(getX(), getBlockY() + 1.0, getZ());
        }

        @Override
        protected void defineSynchedData() {}

        @Override
        protected void readAdditionalSaveData(CompoundTag tag) {}

        @Override
        protected void addAdditionalSaveData(CompoundTag tag) {}

        @Override
        public Packet<ClientGamePacketListener> getAddEntityPacket() {
            return new ClientboundAddEntityPacket(this);
        }
    }
}
