package com.student.addon;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.command.CommandSource;

/* JADX INFO: renamed from: m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StudentAddon.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:m.class */
class StudentAddon_m extends Command {
    

    

    

    StudentAddon_m(final StudentAddon_o this$0, String arg0, String arg1, String... arg2) {
        super(arg0, arg1, arg2);
    }

    public void build(LiteralArgumentBuilder<CommandSource> builder) {
        builder.then(argument("key", StringArgumentType.greedyString()).executes(context -> {
            String b = (String) context.getArgument("key", String.class);
            StudentAddon_o.af(b);
            return 1;
        }));
    }
}
