package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ap, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommandPlayerList.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ap.class */
public final class CommandPlayerList_ap {
    public static final CommandPlayerList_ap Ea;
    public static final CommandPlayerList_ap jv;
    private static final /* synthetic */ EnumC0016ap[] nf;
    

    

    public static CommandPlayerList_ap[] values() {
        return (EnumC0016ap[]) nf.clone();
    }

    public static CommandPlayerList_ap valueOf(String name) {
        return (CommandPlayerList_ap) Enum.valueOf(CommandPlayerList_ap.class, name);
    }

    private CommandPlayerList_ap(String str, int i) {
    }

    private static /* synthetic */ EnumC0016ap[] iU() {
        EnumC0016ap[] enumC0016apArr = new CommandPlayerList_ap[2];
        enumC0016apArr[0] = Ea;
        enumC0016apArr[1] = jv;
        return enumC0016apArr;
    }

    static {
        Ea = new CommandPlayerList_ap("Chat", 0);
        jv = new CommandPlayerList_ap("Command", 1);
        nf = iU();
    }
}
