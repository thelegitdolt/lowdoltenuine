package com.dolthhaven.lowdoltenuine.core.mixin.species;

import com.dolthhaven.lowdoltenuine.other.LDTNConfig;
import com.ninni.species.registry.SpeciesEnchantments;
import com.ninni.species.server.item.CrankbowItem;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(CrankbowItem.class)
public abstract class CrankbowItemMixin {
    @Shadow
    private static int enchantLevel(ItemStack stack, ResourceKey<Enchantment> key) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "getMaxWeight", at = @At("HEAD"), cancellable = true, remap = false)
    private static void stackers(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        int stackSize = LDTNConfig.COMMON.modpackStackSize.get();
        if (stackSize == LDTNConfig.COMMON.modpackStackSize.getDefault()) {
            return;
        }

        cir.setReturnValue(calculateCrankbowStack(stack, stackSize));
    }

    @Unique
    private static int calculateCrankbowStack(ItemStack stack, int stackSize) {
        return stackSize * 2 + enchantLevel(stack, SpeciesEnchantments.CAPACITY) * stackSize;
    }

    @ModifyConstant(method = "add", constant = @Constant(intValue = 64), remap = false)
    private static int stackers(int hi) {
        return LDTNConfig.COMMON.modpackStackSize.get();
    }
}
