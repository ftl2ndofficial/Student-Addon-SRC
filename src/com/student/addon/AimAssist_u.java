package com.student.addon;

import meteordevelopment.meteorclient.utils.entity.Target;

/* JADX INFO: renamed from: u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AimAssist.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:u.class */
/* synthetic */ class AimAssist_u {
    static final /* synthetic */ int[] Dc = new int[Target.values().length];

    static {
        try {
            Dc[Target.Head.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
        }
        try {
            Dc[Target.Body.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
        }
    }
}
