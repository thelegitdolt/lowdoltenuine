package com.dolthhaven.lowdoltenuine;

import com.dolthhaven.lowdoltenuine.utils.Consts;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ItemPropertyFunction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;

public class DMHCustomCrossbows {
    public static void customCrossbows() {
        registerItemProperties();
    }

    private static void registerItemProperties() {
        registerCrossbowIfModLoaded(Consts.BLUNT_ARROW);
        registerCrossbowIfModLoaded(Consts.LARGE_ARROW);
        registerCrossbowIfModLoaded(Consts.SEEKING_ARROW);
        registerCrossbowIfModLoaded(Consts.BURROWING_ARROW);
        registerCrossbowIfModLoaded(Consts.PHASMO_ARROW);
        registerCrossbowIfModLoaded(Consts.RICOCHET_ARROW);
        registerCrossbowIfModLoaded(Consts.TORCH_ARROW);
    }

    private static void registerCrossbowIfModLoaded(Consts.ModResource resource) {
        if (resource.exists()) {
            registerCrossbowPredicate(toProperty(resource), resource);
        }
    }

    private static void registerCrossbowPredicate(String name, Consts.ModResource projectile) {
        ItemProperties.register(Items.CROSSBOW, Lowdoltenuine.rl(name), createCrossbowProjectilePredicate(projectile));
    }

    private static ItemPropertyFunction createCrossbowProjectilePredicate(Consts.ModResource projectile) {
        return (stack, world, entity, i) -> {
            if (!projectile.exists()) return 0.0F;

            ChargedProjectiles projData = stack.get(DataComponents.CHARGED_PROJECTILES);
            return projData != null && projData.contains(projectile.item()) ? 1.0F : 0.0F;
        };
    }

    public static String toProperty(Consts.ModResource resource) {
        return resource.loc().getPath();
    }

    public static ResourceLocation modelPath(Consts.ModResource resource) {
        return Lowdoltenuine.rl("item/crossbow/" + toProperty(resource));
    }
}
