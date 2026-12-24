package com.dolthhaven.lowdoltenuine.core.data.client;

import com.dolthhaven.lowdoltenuine.Lowdoltenuine;
import com.dolthhaven.lowdoltenuine.core.data.LDTNAdvancements;
import com.dolthhaven.lowdoltenuine.utils.AdvancementKey;
import com.dolthhaven.lowdoltenuine.utils.RegUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.codehaus.plexus.util.StringUtils;

import java.util.Arrays;
import java.util.function.Supplier;

import static com.dolthhaven.lowdoltenuine.core.data.LDTNAdvancements.*;
import static com.dolthhaven.lowdoltenuine.core.registry.LDTNBlocks.*;
import static com.dolthhaven.lowdoltenuine.core.registry.LDTNItems.*;

public class LDTNLangs extends LanguageProvider {
    public LDTNLangs(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), Lowdoltenuine.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        this.advancement(PETIOLE, "Steal the crystal from a Frostmaw and kill it for good measure", "The Player's Burden");
        this.advancement(USE_HEART_CRYSTAL_AT_HALF_HEART, "Heart of Glass", "Use a heart crystal to save yourself from very low health");
        this.advancement(WHAT_A_HULLABALOO, "What a Hullabaloo", "Direct some Chimpanzees to kill a Ravager");
        this.advancement(PVZ, "Graze the Roof", "Have a Foliaath eat a zombie at the build limit");
        this.advancement(REWIND_GREAT_DISTANCES, "Applied Quotient Topology", "Travel at least 1500 blocks with the power of a Rewind Potion");
        this.advancement(KILL_STICKBUG_WITH_LIGHTNING, "It's dead! DEAD!!!!!", "Become so bored that you have no choice but to kill a stickbug with lightning");
        this.advancement(KILL_CHARGED_CREEPER_WITH_QUAKE, "The Heavens and the Earth", "Have a Quake kill a Charged Creeper");
        this.advancement(EVAPORATE_NUCLEEPER, "Nuclear Fusion Redux", "Evaporate a Nucleeper with a beam of pure radioactivity");

        this.advancement(NETHER_THRASHER, "Fish Out of Water", "Bring a Great Thrasher to the Nether, then punch it. Just to make their day worse.");
        this.advancement(SPEED_DEMON, "Speed Demon", "Achieve 30 meters per second on a speedometer");
        this.advancement(SLAY_BEWEAGER_WITH_SILVER, "Big Game Hunter", "Slay a Bewereager using a crankbow and silver arrows");
        this.advancement(THUNDERDOME, "Thunderdome", "Kill 3 mimes back to back after they've copied your armor");


        this.add("tooltip.lowdoltenuine.item.whenUsed", "When Used: ");
        this.slabfish("glimmering_weald");
        this.slabfish("seagrass_meadow");
        this.slabfish("blasted_barrens");
        this.slabfish("ant_gardens");

        this.item(ALPHACENE_SALAD);
        this.item(GOLDEN_ECTOPLASM_BUCKET);
        this.item(HEART_GEODE);
        this.item(GOLDEN_MOLTEN_LEAD_BUCKET);

        this.block(WHITE_ENCASED_PIPE, BROWN_ENCASED_PIPE, GRAY_ENCASED_PIPE, LIGHT_GRAY_ENCASED_PIPE, RED_ENCASED_PIPE, ORANGE_ENCASED_PIPE, YELLOW_ENCASED_PIPE, LIME_ENCASED_PIPE, GREEN_ENCASED_PIPE, BLUE_ENCASED_PIPE, LIGHT_BLUE_ENCASED_PIPE, CYAN_ENCASED_PIPE, PURPLE_ENCASED_PIPE, MAGENTA_ENCASED_PIPE, PINK_ENCASED_PIPE, BLACK_ENCASED_PIPE, ROSE_ENCASED_PIPE, MAROON_ENCASED_PIPE, GINGER_ENCASED_PIPE, TAN_ENCASED_PIPE, BEIGE_ENCASED_PIPE, CORAL_ENCASED_PIPE, OLIVE_ENCASED_PIPE, FOREST_ENCASED_PIPE, VERDANT_ENCASED_PIPE, AMBER_ENCASED_PIPE, TEAL_ENCASED_PIPE, MINT_ENCASED_PIPE, AQUA_ENCASED_PIPE, SLATE_ENCASED_PIPE, NAVY_ENCASED_PIPE, INDIGO_ENCASED_PIPE);
        this.block(HEART_CRYSTAL_LAMP, STURDY_DEEPSLATE, DATE_CRATE, ALPHACENE_PATH,
                BAMBOO_BUNDLE, ARID_RAKED_SAND, RED_ARID_RAKED_SAND, ASHEN_RAKED_SAND);

        this.add(ZINC_BRICKS.get(), "Zinc Plated Bricks");
        this.add(ZINC_BRICK_STAIRS.get(), "Zinc Plated Brick Stairs");
        this.add(ZINC_BRICK_SLAB.get(), "Zinc Plated Brick Slab");
        this.add(ZINC_BRICK_WALL.get(), "Zinc Plated Brick Wall");
        this.add(CHISELED_ZINC_BRICKS.get(), "Chiseled Zinc Plated Bricks");

    }

    private void advancement(AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(Lowdoltenuine.MOD_ID, key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.description".formatted(Lowdoltenuine.MOD_ID, key.category(), key.name()), desc);
    }

    private void slabfish(String variant) {
        this.add("slabfish_variant.lowdoltenuine.%s".formatted(variant), titlecase(variant));
    }

    @SafeVarargs
    private void item(Supplier<? extends Item>... item) {
        Arrays.stream(item).forEach(i -> this.add(i.get(), titlecase(RegUtil.itemId(i.get()).getPath())));
    }

    @SafeVarargs
    private void block(Supplier<? extends Block>... block) {
        Arrays.stream(block).forEach(b -> this.add(b.get(), titlecase(RegUtil.blockId(b.get()).getPath())));
    }

    private String titlecase(String code) {
        return StringUtils.capitaliseAllWords(code.replace('_', ' '));
    }
}
