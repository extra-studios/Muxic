package com.musicstudio;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MusicStudio implements ModInitializer {
    public static final String MOD_ID = "musicstudio";
    private static final List<Item> ITEMS = new ArrayList<>();
    public static final EntityType<SeatBlock.Seat> SEAT = EntityType.Builder
            .<SeatBlock.Seat>of(SeatBlock.Seat::new, MobCategory.MISC).sized(0.01f, 0.01f).noSummon().build("seat");
    public static BlockEntityType<CaseBlock.Storage> CASE_STORAGE;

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
        add("double_bass", SoundType.WOOD, 0, 3, 0, 3, 13, 16, 13);
        add("harp", SoundType.WOOD, 0, 2, 0, 5, 14, 16, 11);
        add("flute", SoundType.METAL, 0, 0, 0, 3, 16, 10, 13);
        add("banjo", SoundType.WOOD, 0, 3, 0, 3, 13, 16, 13);
        add("ukulele", SoundType.WOOD, 0, 3, 0, 3, 13, 16, 13);
        add("accordion", SoundType.WOOD, 0, 1, 0, 4, 15, 11, 11);
        add("timpani", SoundType.METAL, 0, 0, 0, 1, 16, 16, 15);
        add("gong", SoundType.METAL, 0, 0, 0, 6, 16, 16, 10);
        add("music_stand", SoundType.METAL, 0, 2, 0, 3, 14, 16, 13);
        add("lit_music_stand", SoundType.METAL, 12, 2, 0, 3, 14, 16, 13);
        add("guitar_rack", SoundType.WOOD, 0, 0, 0, 4, 16, 16, 12);
        add("headphone_hooks", SoundType.WOOD, 0, 0, 0, 8, 16, 14, 16);
        add("record_shelf", SoundType.WOOD, 0, 0, 0, 6, 16, 16, 15);
        add("booth_glass", SoundType.GLASS, 0, 0, 0, 6, 16, 16, 10);
        add("diffuser_panel", SoundType.WOOD, 0, 0, 0, 12, 16, 16, 16);
        add("bass_trap", SoundType.WOOL, 0, 0, 0, 8, 16, 16, 16);
        add("gold_record", SoundType.WOOD, 0, 1, 1, 14, 15, 15, 16);
        add("platinum_record", SoundType.WOOD, 0, 1, 1, 14, 15, 15, 16);
        add("band_poster", SoundType.WOOL, 0, 2, 0, 15, 14, 16, 16);
        add("stage_floor", SoundType.WOOD, 0, 0, 0, 0, 16, 16, 16);
        add("lighting_truss", SoundType.METAL, 12, 0, 2, 4, 16, 16, 12);
        add("spotlight", SoundType.METAL, 15, 2, 0, 3, 14, 16, 14);
        add("monitor_wedge", SoundType.WOOD, 0, 1, 0, 3, 15, 9, 14);
        add("producer_chair", SoundType.METAL, 0, p -> new SeatBlock(p, 9, 2, 0, 3, 14, 9, 13));
        add("green_room_sofa", SoundType.WOOL, 0, p -> new SeatBlock(p, 8, 0, 0, 2, 16, 8, 15));
        add("flight_case", SoundType.WOOD, 0, p -> new CaseBlock(p, 1, 1, 3, 15, 11, 13));
        add("led_strip", SoundType.METAL, 10, p -> new LedBlock(p, 0, 13, 14, 16, 15, 16));
        add("large_mixing_desk", SoundType.METAL, 4, -16, 0, 0, 32, 16, 16);
        add("producer_desk", SoundType.WOOD, 6, -10, 0, 1, 26, 13, 15);
        add("outboard_rack", SoundType.METAL, 3, 1, 0, 2, 15, 16, 15);
        add("preamp_rack", SoundType.METAL, 3, 1, 0, 2, 15, 16, 15);
        add("red_audio_interface", SoundType.METAL, 0, 1, 0, 4, 15, 6, 12);
        add("monitor_controller", SoundType.METAL, 0, 4, 0, 5, 12, 5, 12);
        add("talkback_mic", SoundType.METAL, 0, 4, 0, 4, 12, 16, 11);
        add("monitor_stand", SoundType.WOOD, 0, 3, 0, 4, 13, 16, 13);
        add("main_monitor", SoundType.WOOD, 0, 0, 0, 6, 16, 16, 16);
        add("coffee_table", SoundType.WOOD, 0, -1, 0, 1, 17, 9, 15);
        add("coffee_machine", SoundType.METAL, 0, 3, 0, 4, 13, 14, 13);
        add("mini_fridge", SoundType.METAL, 0, 2, 0, 2, 14, 15, 14);
        add("studio_rug", SoundType.WOOL, 0, 0, 0, 0, 16, 1, 16);
        add("desk_lamp", SoundType.METAL, 12, 3, 0, 6, 11, 16, 12);
        add("acoustic_cloud", SoundType.WOOL, 0, 0, 11, 0, 16, 14, 16);
        add("studio_clock", SoundType.METAL, 0, 2, 3, 13, 14, 15, 16);
        add("session_whiteboard", SoundType.WOOD, 0, 0, 1, 13, 16, 15, 16);
        add("leather_sofa", SoundType.WOOL, 0, p -> new SeatBlock(p, 8, 0, 0, 2, 16, 8, 15));
        add("amp_mic", SoundType.METAL, 0, 3, 0, 3, 13, 12, 16);
        add("ribbon_mic", SoundType.METAL, 0, 3, 0, 3, 13, 16, 13);
        add("broadcast_mic", SoundType.METAL, 0, 1, 0, 2, 13, 16, 14);
        add("drum_mic", SoundType.METAL, 0, 3, 0, 3, 13, 14, 15);
        add("overhead_mics", SoundType.METAL, 0, 3, 0, 3, 13, 16, 13);
        add("vintage_mic", SoundType.METAL, 0, 4, 0, 4, 12, 16, 12);
        add("mini_practice_amp", SoundType.WOOD, 0, 1, 0, 4, 15, 14, 12);
        add("silver_twin_amp", SoundType.WOOD, 0, -2, 0, 3, 18, 16, 15);
        add("blue_vintage_combo", SoundType.WOOD, 0, 0, 0, 3, 16, 19, 15);
        add("bass_combo_amp", SoundType.WOOD, 0, 0, 0, 3, 16, 18, 15);
        add("guitar_amp_stack", SoundType.WOOD, 0, 0, 0, 3, 16, 32, 15);
        add("orange_amp_stack", SoundType.WOOD, 0, -1, 0, 3, 17, 31, 15);
        add("purple_mini_stack", SoundType.WOOD, 0, 1, 0, 3, 15, 32, 15);
        add("bass_amp_tower", SoundType.WOOD, 0, -2, 0, 3, 18, 30, 15);

        Block door = Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(MOD_ID, "soundproof_door"),
                new SoundproofDoorBlock(properties(SoundType.WOOD, 0)));
        ITEMS.add(Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "soundproof_door"),
                new DoubleHighBlockItem(door, new Item.Properties())));

        Registry.register(BuiltInRegistries.ENTITY_TYPE, new ResourceLocation(MOD_ID, "seat"), SEAT);
        CASE_STORAGE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, new ResourceLocation(MOD_ID, "flight_case"),
                BlockEntityType.Builder.of(CaseBlock.Storage::new,
                        BuiltInRegistries.BLOCK.get(new ResourceLocation(MOD_ID, "flight_case"))).build(null));

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, new ResourceLocation(MOD_ID, "studio"),
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup." + MOD_ID))
                        .icon(() -> new ItemStack(ITEMS.get(1)))
                        .displayItems((parameters, output) -> ITEMS.forEach(output::accept))
                        .build());
    }

    private static void add(String name, SoundType sound, int light,
                            double x1, double y1, double z1, double x2, double y2, double z2) {
        add(name, sound, light, p -> new StudioBlock(p, x1, y1, z1, x2, y2, z2));
    }

    private static void add(String name, SoundType sound, int light,
                            Function<BlockBehaviour.Properties, Block> factory) {
        ResourceLocation id = new ResourceLocation(MOD_ID, name);
        Block block = Registry.register(BuiltInRegistries.BLOCK, id, factory.apply(properties(sound, light)));
        ITEMS.add(Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties())));
    }

    private static BlockBehaviour.Properties properties(SoundType sound, int light) {
        return BlockBehaviour.Properties.of()
                .strength(0.8f).sound(sound).noOcclusion().lightLevel(state -> light);
    }
}
