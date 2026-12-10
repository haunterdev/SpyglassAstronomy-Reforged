package com.xy.spyglass_astronomy_reforged.commands;

import com.mojang.brigadier.tree.LiteralCommandNode;

import com.xy.spyglass_astronomy_reforged.commands.admin_subcommands.*;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;

public class AdminCommand {
    public static LiteralCommandNode<CommandSourceStack> getCommandNode() {
        LiteralCommandNode<CommandSourceStack> adminNode = Commands
            .literal("sga:admin")
            .build();

        adminNode.addChild(BypassCommand.getCommandNode());
        adminNode.addChild(ChangesCommand.getCommandNode());
        adminNode.addChild(ConstellationsCommand.getCommandNode());
        adminNode.addChild(RenameCommand.getCommandNode());
        adminNode.addChild(SeedCommand.getCommandNode());
        adminNode.addChild(StarCountCommand.getCommandNode());
        adminNode.addChild(YearLengthCommand.getCommandNode());

        return adminNode;
    }
}
