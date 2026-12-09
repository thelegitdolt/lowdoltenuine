package com.dolthhaven.lowdoltenuine.core.data;

import com.bobmowzie.mowziesmobs.server.entity.EntityHandler;
import com.bobmowzie.mowziesmobs.server.item.ItemHandler;
import com.bobmowzie.mowziesmobs.server.loot.LootConditionFrostmawHasCrystal;
import com.dolthhaven.lowdoltenuine.Lowdoltenuine;
import com.dolthhaven.lowdoltenuine.core.data.tag.LDTNTags;
import com.dolthhaven.lowdoltenuine.core.datapacks.criteriatriggers.RewindDistanceTrigger;
import com.dolthhaven.lowdoltenuine.core.datapacks.criteriatriggers.SpeedometerTrigger;
import com.dolthhaven.lowdoltenuine.core.datapacks.criteriatriggers.ThunderdomeTrigger;
import com.dolthhaven.lowdoltenuine.core.datapacks.criteriatriggers.WatchMobDieTrigger;
import com.dolthhaven.lowdoltenuine.core.datapacks.lootconditions.EntityIDCondition;
import com.dolthhaven.lowdoltenuine.core.datapacks.lootconditions.HealthLootCondition;
import com.dolthhaven.lowdoltenuine.core.datapacks.lootconditions.IsChargedCreeperCondition;
import com.dolthhaven.lowdoltenuine.core.registry.LDTNAdvancementTriggers;
import com.dolthhaven.lowdoltenuine.utils.AdvancementKey;
import com.dolthhaven.lowdoltenuine.utils.Consts;
import com.dolthhaven.lowdoltenuine.utils.RegUtil;
import com.teamabnormals.caverns_and_chasms.core.registry.CCEntityTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.neoforged.neoforge.common.conditions.AndCondition;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class LDTNAdvancements implements AdvancementProvider.AdvancementGenerator {
    public static AdvancementProvider create(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup) {
        return new AdvancementProvider(event.getGenerator().getPackOutput(), lookup, event.getExistingFileHelper(), List.of(new LDTNAdvancements()));
    }

    public static final AdvancementKey USE_HEART_CRYSTAL_AT_HALF_HEART = new AdvancementKey("adventure", "use_heart_crystal_at_half_heart");
    public static final AdvancementKey REWIND_GREAT_DISTANCES = new AdvancementKey("nether", "rewind_great_distances");
    public static final AdvancementKey WHAT_A_HULLABALOO = new AdvancementKey("husbandry", "what_a_hullabaloo");
    public static final AdvancementKey KILL_CHARGED_CREEPER_WITH_QUAKE = new AdvancementKey("other", "kill_charged_creeper_with_quake");
    public static final AdvancementKey PVZ = new AdvancementKey("mowzies", "pvz");
    public static final AdvancementKey THUNDERDOME = new AdvancementKey("adventure", "thunderdome");
    public static final AdvancementKey SLAY_BEWEAGER_WITH_SILVER = new AdvancementKey("other", "slay_bewereager_with_silver");
    public static final AdvancementKey KILL_STICKBUG_WITH_LIGHTNING = new AdvancementKey("adventure", "kill_stickbug_with_lightning");
    public static final AdvancementKey PETIOLE = new AdvancementKey("mowzies", "petiole");
    public static final AdvancementKey SPEED_DEMON = new AdvancementKey("adventure", "speed_demon");
    public static final AdvancementKey EVAPORATE_NUCLEEPER = new AdvancementKey("adventure", "evaporate_nucleeper");
    public static final AdvancementKey NETHER_THRASHER = new AdvancementKey("nether", "nether_thrasher");

    @Override
    public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {
        Item heartCrystal = RegUtil.item(Consts.HEART_CRYSTAL_ITEM.loc());
        USE_HEART_CRYSTAL_AT_HALF_HEART.goal(Consts.MINECRAFT.rl("adventure/root"), () -> heartCrystal)
                .addCriterion("use_the_heart", LDTNAdvancementTriggers.USE_HEART_CRYSTAL.get().createCriterion(
                        new PlayerTrigger.TriggerInstance(pred(new HealthLootCondition(MinMaxBounds.Doubles.atMost(2))))
                )).save(consumer, adventure("use_heart_crystal_at_half_heart"));

        REWIND_GREAT_DISTANCES.challenge(Consts.MINECRAFT.rl("nether/brew_potion"), CCItems.BEJEWELED_PEARL)
                .addCriterion("apply_quotient_topology", RewindDistanceTrigger.TriggerInstance.withDistance(1500))
                .save(consumer, nether("rewind_great_distances"));

        WHAT_A_HULLABALOO.goal(Consts.NEAPOLITAN.rl("husbandry/chimpanzee_attack"), Consts.BANANARROW::item)
                .addCriterion("hully_bloo", WatchMobDieTrigger.TriggerInstance.withType(Consts.CHIMPANZEE.loc(), EntityType.RAVAGER))
                .save(consumer, husbandry("what_a_hullabaloo"));
        PVZ.goal(Consts.MOWZIES_MOBS.rl("kill_foliaath"), () -> Items.FLOWER_POT)
                .addCriterion("pvz", WatchMobDieTrigger.TriggerInstance.withType(LDTNTags.Entity.HUMANOID_ZOMBIES, Consts.FOLIAATH.loc(), EntityPredicate.Builder.entity().located(LocationPredicate.Builder.atYLocation(MinMaxBounds.Doubles.atLeast(300))).build()))
                .save(consumer, other("pvz"));
        KILL_CHARGED_CREEPER_WITH_QUAKE.goal(Consts.SPECIES.rl("species/v3/kill_ten_mobs_with_quake"), Consts.KINETIC_CORE::item)
                .addCriterion("quake_kill_chainsaw_kill", WatchMobDieTrigger.TriggerInstance.emptyVictim(new IsChargedCreeperCondition(true), Consts.QUAKE.loc()))
                .save(consumer, other("kill_charged_creeper_with_quake"));
        THUNDERDOME.goal(Consts.MINECRAFT.rl("adventure/kill_a_mob"), Consts.MIME_HEAD::item)
                .addCriterion("thunderdome", ThunderdomeTrigger.TriggerInstance.domes(3))
                .save(consumer, adventure("thunderdome"));

        SLAY_BEWEAGER_WITH_SILVER.goal(Consts.SPECIES.rl("species/v3/v3"), Consts.CRANKBOW::item)
                .addCriterion("large_arrow_kill", CriteriaTriggers.PLAYER_KILLED_ENTITY.createCriterion(new KilledTrigger.TriggerInstance(
                            pred(reqHoldingItem(Consts.CRANKBOW.item())),
                            pred(new EntityIDCondition(Consts.BEWEREAGER.loc())),
                            Optional.of(DamageSourcePredicate.Builder.damageType().direct(EntityPredicate.Builder.entity().of(CCEntityTypes.LARGE_ARROW.get())).build())
                        )))
                .save(consumer, other("slay_bewereager_with_silver"));


        EVAPORATE_NUCLEEPER.goal(Consts.ALEXS_CAVES.rl("alexscaves/tame_tremorzilla"), Consts.MUSIC_DISC_FUSION::item)
                .addCriterion("nucleeper_gets_evapped", WatchMobDieTrigger.TriggerInstance.specifyVictim(Consts.NUCLEEPER.loc(),
                                DamageSourceCondition.hasDamageSource(DamageSourcePredicate.Builder.damageType().tag(TagPredicate.is(LDTNTags.DamageTypes.TREMORZILLA_BEAM))).build(),
                                Consts.TREMORZILLA.loc()))
                .save(consumer, other("evaporate_nucleeper"));

        KILL_STICKBUG_WITH_LIGHTNING.goal(Consts.MINECRAFT.rl("adventure/throw_trident"), Consts.SUSPICIOUS_STICK::item)
                .addCriterion("kill_bug", CriteriaTriggers.CHANNELED_LIGHTNING.createCriterion(new ChanneledLightningTrigger.TriggerInstance(Optional.empty(), List.of(ContextAwarePredicate.create(new EntityIDCondition(Consts.STICKBUG.loc()))))))
                .save(consumer, adventure("kill_stickbug_with_lightning"));
        SPEED_DEMON.goal(Consts.MINECRAFT.rl("adventure/sleep_in_bed"), Consts.SPEEDOMETER::item)
                .addCriterion("be_fast", SpeedometerTrigger.withDistance(0.67))
                .save(consumer, adventure("speed_demon"));
        NETHER_THRASHER.challenge(Consts.MINECRAFT.rl("nether/root"), Consts.THRASHER_TOOTH::item)
                .addCriterion("thrasher_in_nether_whatit_boutta_do", CriteriaTriggers.PLAYER_HURT_ENTITY.createCriterion(new PlayerHurtEntityTrigger.TriggerInstance(Optional.empty(), Optional.empty(),
                        pred(new EntityIDCondition(Consts.GREAT_THRASHER.loc()), entityHasCond(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.inDimension(Level.NETHER)))))))
                .save(consumer, nether("nether_thrasher"));
        PETIOLE.goal(Consts.MOWZIES_MOBS.rl("kill_frostmaw"), ItemHandler.PETIOLE_MUSIC_DISC.get())
                .addCriterion("petiole", CriteriaTriggers.PLAYER_KILLED_ENTITY.createCriterion(new KilledTrigger.TriggerInstance(Optional.empty(),
                    pred(entityHasCond(reqType(begin(), EntityHandler.FROSTMAW.get())), new LootConditionFrostmawHasCrystal()),
        Optional.empty()))).save(consumer, PETIOLE.str());
    }

    private static String adventure(String name) {
        return Lowdoltenuine.rl("adventure/" + name).toString();
    }

    private static String other(String name) {
        return Lowdoltenuine.rl("other/" + name).toString();
    }

    private static String husbandry(String name) {
        return Lowdoltenuine.rl("husbandry/" + name).toString();
    }

    private static String nether(String name) {
        return Lowdoltenuine.rl("nether/" + name).toString();
    }

    private static LootItemCondition entityHasCond(EntityPredicate.Builder predicate) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, predicate).build();
    }

    private static EntityPredicate.Builder begin() {
        return EntityPredicate.Builder.entity();
    }

    private static EntityPredicate.Builder reqType(EntityPredicate.Builder predicate, EntityType<?> entity) {
        return predicate.entityType(EntityTypePredicate.of(entity));
    }

    private static Advancement.Builder createAdvancement(String name, String category, ResourceLocation parent, Supplier<Item> icon, AdvancementType frame, boolean showToast, boolean announceToChat, boolean hidden, int xpLevel) {
        AdvancementRewards rewards = xpLevel != 0 ? AdvancementRewards.Builder.experience(xpLevel).build() : AdvancementRewards.EMPTY;
        return Advancement.Builder.advancement().parent(Advancement.Builder.advancement().build(parent)).display(icon.get(),
                Lowdoltenuine.WRAPPED_ID.translatable("advancements.%s." + category + "." + name + ".title"),
                Lowdoltenuine.WRAPPED_ID.translatable("advancements.%s." + category + "." + name + ".description"),
                null, frame, showToast, announceToChat, hidden).rewards(rewards);
    }

    private static Optional<ContextAwarePredicate> pred(LootItemCondition... conditions) {
        return Optional.of(ContextAwarePredicate.create(conditions));
    }

    private static LootItemCondition reqHoldingItem(Item item) {
        return new AnyOfCondition.Builder(
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                new EntityEquipmentPredicate.Builder().mainhand(ItemPredicate.Builder.item().of(item)))
                                .build()),
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                        new EntityEquipmentPredicate.Builder().offhand(ItemPredicate.Builder.item().of(item)))
                                .build())
        ).build();

    }
}