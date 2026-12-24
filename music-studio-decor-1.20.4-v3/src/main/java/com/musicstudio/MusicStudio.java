package com.musicstudio;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;

public class MusicStudio implements ModInitializer {
    public static final String MOD_ID = "musicstudio";
    private static final List<Item> ITEMS = new ArrayList<>();

    @Override
    public void onInitialize() {
        add("studio_desk", SoundType.WOOD, 0, 0, 0, 0, 16, 16, 16);
        add("upright_piano", SoundType.WOOD, 0, 0, 0, 2, 16, 16, 16);
        add("synth_keyboard", SoundType.METAL, 0, 0, 0, 4, 16, 14, 12);
        add("piano_bench", SoundType.WOOD, 0, 2, 0, 4, 14, 10, 12);
        add("drum_kit", SoundType.METAL, 0, 0, 0, 2, 16, 16, 14);
        add("cymbal_stand", SoundType.METAL, 0, 3, 0, 3, 13, 16, 13);
        add("electric_guitar", SoundType.WOOD, 0, 4, 0, 6, 12, 16, 13);
        add("acoustic_guitar", SoundType.WOOD, 0, 3, 0, 6, 13, 16, 13);
        add("bass_guitar", SoundType.WOOD, 0, 4, 0, 6, 12, 16, 13);
        add("saxophone", SoundType.METAL, 0, 3, 0, 5, 13, 16, 13);
        add("guitar_amp", SoundType.WOOD, 0, 1, 0, 4, 15, 13, 12);
        add("vocal_mic", SoundType.METAL, 0, 3, 0, 3, 13, 16, 15);
        add("condenser_mic", SoundType.METAL, 0, 4, 0, 3, 12, 16, 15);
        add("studio_monitor", SoundType.WOOD, 0, 3, 0, 4, 13, 14, 13);
        add("mixing_console", SoundType.METAL, 0, 0, 0, 1, 16, 6, 15);
        add("computer_workstation", SoundType.METAL, 7, 0, 0, 2, 16, 15, 15);
        add("audio_rack", SoundType.METAL, 0, 1, 0, 3, 15, 16, 13);
        add("headphone_stand", SoundType.WOOD, 0, 3, 0, 5, 13, 12, 11);
        add("drum_machine", SoundType.METAL, 0, 2, 0, 3, 14, 3, 13);
        add("turntable", SoundType.METAL, 0, 1, 0, 2, 15, 5, 14);
        add("tape_recorder", SoundType.METAL, 0, 0, 0, 6, 16, 14, 13);
        add("acoustic_panel", SoundType.WOOL, 0, 0, 0, 14, 16, 16, 16);
        add("on_air_sign", SoundType.METAL, 10, 1, 1, 13, 15, 15, 16);
        add("hanging_guitar_red", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_guitar_gold", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_guitar_black_v", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_guitar_blue", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_guitar_purple", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_bass_sunburst", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_bass_white", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_bass_green", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_bass_blue_v", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("hanging_bass_red_star", SoundType.WOOD, 0, 3, 0, 12, 13, 16, 16);
        add("daw_laptop", SoundType.METAL, 7, 2, 0, 3, 14, 10, 13);
        add("daw_monitor", SoundType.METAL, 7, 0, 0, 7, 16, 16, 13);
        add("midi_pad_controller", SoundType.METAL, 0, 2, 0, 3, 14, 3, 13);
        add("pedalboard", SoundType.METAL, 0, 0, 0, 4, 16, 4, 12);
        add("modular_synth", SoundType.METAL, 0, 0, 0, 9, 16, 16, 16);
        add("amp_stack", SoundType.WOOD, 0, 0, 0, 4, 16, 16, 13);
        add("subwoofer", SoundType.WOOD, 0, 2, 0, 3, 14, 13, 14);
        add("patch_bay", SoundType.METAL, 0, 1, 0, 4, 15, 11, 13);
        add("cable_reel", SoundType.METAL, 0, 2, 0, 3, 14, 12, 13);
        add("violin", SoundType.WOOD, 0, 4, 0, 6, 12, 16, 13);
        add("cello", SoundType.WOOD, 0, 2, 0, 6, 14, 16, 14);
        add("trumpet", SoundType.METAL, 0, 1, 0, 6, 15, 14, 10);
        add("congas", SoundType.WOOD, 0, 0, 0, 4, 16, 16, 12);
        add("xylophone", SoundType.METAL, 0, 0, 0, 3, 16, 12, 13);
        add("grand_piano", SoundType.WOOD, 0, 0, 0, 0, 16, 16, 16);
        add("concert_grand_piano", SoundType.WOOD, 0, 0, 0, 0, 16, 16, 16);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, new ResourceLocation(MOD_ID, "studio"),
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup." + MOD_ID))
                        .icon(() -> new ItemStack(ITEMS.get(1)))
                        .displayItems((parameters, output) -> ITEMS.forEach(output::accept))
                        .build());
    }

    private static void add(String name, SoundType sound, int light,
                            double x1, double y1, double z1, double x2, double y2, double z2) {
        ResourceLocation id = new ResourceLocation(MOD_ID, name);
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .strength(0.8f).sound(sound).noOcclusion().lightLevel(state -> light);
        Block block = Registry.register(BuiltInRegistries.BLOCK, id,
                new StudioBlock(properties, x1, y1, z1, x2, y2, z2));
        ITEMS.add(Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties())));
    }
}
