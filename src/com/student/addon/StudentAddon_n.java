package com.student.addon;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.command.CommandSource;

/* JADX INFO: renamed from: n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StudentAddon.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:n.class */
class StudentAddon_n extends Command {
    StudentAddon_n(final StudentAddon_o this$0, String arg0, String arg1, String... arg2) {
        super(arg0, arg1, arg2);
    }

    public void build(LiteralArgumentBuilder<CommandSource> builder) {
        builder.executes(context -> {
            StudentAddon_o.ac();
            return 1;
        });
    }
}
