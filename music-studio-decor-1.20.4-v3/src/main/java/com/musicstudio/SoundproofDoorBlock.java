package com.musicstudio;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.List;

/** A two-block-tall door that drops itself once. */
public class SoundproofDoorBlock extends DoorBlock {
    public SoundproofDoorBlock(Properties properties) {
        super(BlockSetType.OAK, properties);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return state.getValue(HALF) == DoubleBlockHalf.LOWER ? List.of(new ItemStack(this)) : List.of();
    }
}
