package com.dolthhaven.lowdoltenuine.core.data.client;

import com.dolthhaven.lowdoltenuine.DMHCustomCrossbows;
import com.dolthhaven.lowdoltenuine.Lowdoltenuine;
import com.dolthhaven.lowdoltenuine.integration.DyeDepotIntegration;
import com.dolthhaven.lowdoltenuine.utils.Consts;
import com.dolthhaven.lowdoltenuine.utils.RegUtil;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static com.dolthhaven.lowdoltenuine.core.registry.LDTNItems.ALPHACENE_SALAD;
import static com.dolthhaven.lowdoltenuine.core.registry.LDTNItems.HEART_GEODE;


public class LDTNItemModelGen extends BlueprintItemModelProvider {
    public LDTNItemModelGen(GatherDataEvent e) {
        super(e.getGenerator().getPackOutput(), Lowdoltenuine.MOD_ID, e.getExistingFileHelper());
    }

    @Override
    protected void registerModels() {
        this.basicItemWithWeirdPath(HEART_GEODE, Consts.HEART_CRYSTALS.rl("block/heart_crystal"));
        this.generatedItem(ALPHACENE_SALAD);
        this.pipes();

        crossbow(Consts.LARGE_ARROW);
        crossbow(Consts.BLUNT_ARROW);
        crossbow(Consts.RICOCHET_ARROW);
        crossbow(Consts.SEEKING_ARROW);
        crossbow(Consts.PHASMO_ARROW);
        crossbow(Consts.SEEKING_ARROW);
        crossbow(Consts.TORCH_ARROW);
    }

    private void basicItemWithWeirdPath(ItemLike itemLike, ResourceLocation location) {
        this.getBuilder(id(itemLike.asItem()).toString()).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", location);
    }

    private void crossbow(Consts.ModResource resource) {
        this.getBuilder(DMHCustomCrossbows.modelPath(resource).getPath()).parent(new ModelFile.UncheckedModelFile("item/crossbow"))
                .texture("layer0", Lowdoltenuine.rl("item/crossbow/crossbow_" + resource.loc().getPath()));
    }

    private ResourceLocation id(Item item) {
        return RegUtil.itemId(item);
    }

    private void pipes() {
        for (ResourceLocation dyeColor : DyeDepotIntegration.DYES.get()) {
            ResourceLocation pipeLoc = Lowdoltenuine.rl(dyeColor.getPath() + "_encased_pipe");
            ResourceLocation glassLoc = dyeColor.withSuffix("_stained_glass");
            this.withExistingParent(pipeLoc.getPath(), Lowdoltenuine.rl("item/encased_pipe_no_zfight"))
                    .texture("glass", glassLoc.withPath(a -> "block/" + a));
        }
    }
}
