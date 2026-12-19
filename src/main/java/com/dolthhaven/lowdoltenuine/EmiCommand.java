package com.dolthhaven.lowdoltenuine;

import com.mojang.brigadier.CommandDispatcher;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.FluidEmiStack;
import dev.emi.emi.api.stack.ItemEmiStack;
import dev.emi.emi.search.EmiSearch;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.util.List;

@SuppressWarnings("UnstableApiUsage")
public class EmiCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("emipaste")
                .executes(command -> {
                    List<? extends EmiIngredient> ingredients = EmiSearch.stacks;
                    Minecraft.getInstance().keyboardHandler.setClipboard(makeList(ingredients));
                    command.getSource().sendSuccess(() -> Component.literal("Copied %d stacks to clipboard".formatted(ingredients.size())), true);
                    return 0;
                }));
    }

    private static String makeList(List<? extends EmiIngredient> ingredients) {
        StringBuilder builder = new StringBuilder();
        ingredients.forEach(ing -> builder.append(toStringEmiStack(ing)).append(", "));
        return builder.toString();
    }

    private static String toStringEmiStack(EmiIngredient ing) {
        if (ing instanceof EmiStack stack) {
            if (stack instanceof ItemEmiStack itemEmiStack) {
                return "item:" + itemEmiStack.getId().toString();
            } else if (stack instanceof FluidEmiStack fluidEmiStack) {
                return "fluid:" + fluidEmiStack.getId().toString();
            } else return stack.toString();
        } return "";
    }
}
