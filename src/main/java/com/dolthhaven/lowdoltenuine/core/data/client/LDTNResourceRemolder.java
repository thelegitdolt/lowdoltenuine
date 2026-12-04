package com.dolthhaven.lowdoltenuine.core.data.client;

import com.dolthhaven.lowdoltenuine.DMHCustomCrossbows;
import com.dolthhaven.lowdoltenuine.Lowdoltenuine;
import com.dolthhaven.lowdoltenuine.utils.Consts;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.teamabnormals.blueprint.common.remolder.RemolderTypes;
import com.teamabnormals.blueprint.common.remolder.data.DynamicReference;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import com.teamabnormals.blueprint.core.util.modification.selection.selectors.NamesResourceSelector;
import net.minecraft.Util;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.HashMap;
import java.util.Map;

public class LDTNResourceRemolder extends RemolderProvider {
    public LDTNResourceRemolder(GatherDataEvent event) {
        super(Lowdoltenuine.MOD_ID, PackOutput.Target.RESOURCE_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        crossbow(Consts.LARGE_ARROW);
        crossbow(Consts.BLUNT_ARROW);
        crossbow(Consts.RICOCHET_ARROW);
        crossbow(Consts.SEEKING_ARROW);
        crossbow(Consts.PHASMO_ARROW);
        crossbow(Consts.SEEKING_ARROW);
        crossbow(Consts.TORCH_ARROW);
    }

    private void crossbow(Consts.ModResource resource) {
        this.entry("crossbow/" + resource.loc().getPath())
                .path(new NamesResourceSelector(Consts.MINECRAFT.rl("models/item/crossbow")))
                .remolder(RemolderTypes.add(DynamicReference.target("overrides[]"),
                        DynamicReference.value(Overrider.forCrossbow(resource), Overrider.CODEC)));
    }

    private record Overrider(Map<String, Float> predicates, ResourceLocation model) {
        public static final Codec<Overrider> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.unboundedMap(Codec.STRING, Codec.FLOAT).fieldOf("predicate").forGetter(Overrider::predicates),
            ResourceLocation.CODEC.fieldOf("model").forGetter(Overrider::model)
        ).apply(inst, Overrider::new));

        public static Overrider forCrossbow(Consts.ModResource resource) {
            String proj = DMHCustomCrossbows.toProperty(resource);
            return new Overrider(Util.make(new HashMap<>(), map -> {
                map.put(Lowdoltenuine.rl(proj).toString(), 1.0f);
                map.put("charged", 1.0f);
            }), DMHCustomCrossbows.modelPath(resource));
        }
    }
}
