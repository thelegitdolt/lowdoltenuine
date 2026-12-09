package com.dolthhaven.lowdoltenuine.core.data.client;

import com.dolthhaven.lowdoltenuine.Lowdoltenuine;
import com.dolthhaven.lowdoltenuine.core.data.LDTNAdvancements;
import com.dolthhaven.lowdoltenuine.utils.AdvancementKey;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class LDTNLangs extends LanguageProvider {
    public LDTNLangs(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), Lowdoltenuine.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        advancement(LDTNAdvancements.PETIOLE, "The Player's Burden", "Steal the crystal from a Frostmaw and kill it for good measure");
    }

    private void advancement(AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(Lowdoltenuine.MOD_ID, key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.description".formatted(Lowdoltenuine.MOD_ID, key.category(), key.name()), desc);
    }
}
