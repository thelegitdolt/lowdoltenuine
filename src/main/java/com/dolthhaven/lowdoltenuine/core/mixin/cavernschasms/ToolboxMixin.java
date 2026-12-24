package com.dolthhaven.lowdoltenuine.core.mixin.cavernschasms;

import com.dolthhaven.lowdoltenuine.other.LDTNConfig;
import com.teamabnormals.caverns_and_chasms.common.inventory.ToolboxSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ToolboxSlot.class)
public class ToolboxMixin {
    @Inject(method = "canPlaceInToolbox", at = @At("HEAD"), cancellable = true)
    private static void enableMoreTools(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.getMaxStackSize() == 1 && LDTNConfig.COMMON.toolboxesPermissable.get()) cir.setReturnValue(true);
    }
}
