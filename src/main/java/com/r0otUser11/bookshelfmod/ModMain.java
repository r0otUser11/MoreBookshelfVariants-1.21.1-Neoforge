package com.r0otUser11.bookshelfmod;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

@Mod(ModMain.MODID)
public class ModMain {

    public static final String MODID = "bookshelfmod";

    public ModMain(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
    }
    @SubscribeEvent
    public void onPlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getLevel().isClientSide()) return;

        BlockState placed = event.getPlacedBlock();
        if (placed.is(Blocks.BOOKSHELF) && placed.hasProperty(CustomBookshelfBlock.VARIANT)) {
            int roll = event.getLevel().getRandom().nextInt(18);
            int variant = switch (roll) {
                case 0, 1 -> 0;
                case 2, 3 -> 1;
                case 4, 5 -> 2;
                case 6, 7 -> 3;
                case 8, 9 -> 4;
                case 10, 11 -> 5;
                case 12 -> 6;
                case 13, 14 -> 7;
                case 15, 16 -> 8;
                default -> 9; // вес 1 -> bookshelf_9 (будет светиться на 15!)
            };
            event.getLevel().setBlock(event.getPos(), placed.setValue(CustomBookshelfBlock.VARIANT, variant), 3);
        }
    }
}