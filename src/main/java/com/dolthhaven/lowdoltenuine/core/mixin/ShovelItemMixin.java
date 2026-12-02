package com.dolthhaven.lowdoltenuine.core.mixin;

import com.dolthhaven.lowdoltenuine.core.registry.LDTNBlocks;
import com.dolthhaven.lowdoltenuine.utils.Consts;
import com.dolthhaven.lowdoltenuine.utils.RegUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.Optional;

@Mixin(ShovelItem.class)
public class ShovelItemMixin {
    @WrapOperation(method = "getShovelPathingState", at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;"))
    private static <K, V> V getMap(Map instance, Object block, Operation<V> original) {
        Optional<V> state = Optional.ofNullable(original.call(instance, block));
        if (state.isEmpty() && RegUtil.blockId((Block) block).equals(Consts.ALPHACENE_GRASS_BLOCK.loc())) {
            return (V) LDTNBlocks.ALPHACENE_PATH.get().defaultBlockState();
        } return state.orElse(null);
    }

}
