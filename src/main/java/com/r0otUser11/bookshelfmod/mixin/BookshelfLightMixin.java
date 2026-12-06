package com.r0otUser11.bookshelfmod.mixin;

import com.r0otUser11.bookshelfmod.CustomBookshelfBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(Blocks.class)
public class BookshelfLightMixin {

    @Redirect(
            method = "<clinit>",
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "stringValue=bookshelf")
            ),
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;",
                    ordinal = 0
            )
    )
    private static Block bookshelfmod$createVariantBookshelf(BlockBehaviour.Properties properties) {
        return new CustomBookshelfBlock(properties);
    }
}