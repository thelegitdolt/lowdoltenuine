package com.dolthhaven.lowdoltenuine;

import com.mojang.brigadier.CommandDispatcher;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.search.EmiSearch;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

import java.util.List;

public class EmiCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("emipaste")
                .executes(command -> {
                    List<? extends EmiIngredient> ingredients = EmiSearch.stacks;
                    return 0;
                }));
    }
}
