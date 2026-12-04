package com.dolthhaven.lowdoltenuine.integration.emi;

import com.dolthhaven.lowdoltenuine.other.LDTNConfig;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.Comparison;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.violetmoon.quark.addons.oddities.module.BackpackModule;

@EmiEntrypoint
@SuppressWarnings("unused")
public class EmiIntegration implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        registry.addRecipeHandler(BackpackModule.menuType, new BackpackScreenHandler());

        Comparison potionComparison = Comparison.compareComponents();
        registry.setDefaultComparison(CCItems.TETHER_POTION.get(), potionComparison);
        registry.setDefaultComparison(CCItems.IMPACT_POTION.get(), potionComparison);
        registry.setDefaultComparison(CCItems.TRAIL_POTION.get(), potionComparison);

        if (LDTNConfig.CLIENT.hidePotions.get()) {
            registry.removeEmiStacks(a -> {
                ItemStack stack = a.getItemStack();
                if (stack.isEmpty() || !stack.has(DataComponents.POTION_CONTENTS)) return false;

                PotionContents potionContents = stack.get(DataComponents.POTION_CONTENTS);
                Holder<Potion> potion = potionContents.potion().orElse(null);

                // do not hide non-potions and water potions
                if (potion == null || potionContents.is(Potions.WATER)) return false;

                // hide all non-water variant potions
                else if (stack.getItem() != Items.POTION) return true;

                String potionType = BuiltInRegistries.POTION.getKey(potion.value()).toString();

                // hides all normal potions that are long and strong and subtle variants
                if (potionType.contains("long") || potionType.contains("strong")) return true;

                return false;
            });
        }
    }
}