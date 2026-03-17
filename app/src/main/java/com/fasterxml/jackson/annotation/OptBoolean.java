package com.fasterxml.jackson.annotation;

/* JADX INFO: loaded from: classes4.dex */
public enum OptBoolean {
    TRUE,
    FALSE,
    DEFAULT;

    public final Boolean asBoolean() {
        if (this == DEFAULT) {
            return null;
        }
        return this == TRUE ? Boolean.TRUE : Boolean.FALSE;
    }

    public static OptBoolean fromBoolean(Boolean bool) {
        return bool == null ? DEFAULT : bool.booleanValue() ? TRUE : FALSE;
    }

    public static boolean equals(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2 == null;
        }
        return bool.equals(bool2);
    }

    public final boolean asPrimitive() {
        return this == TRUE;
    }
}
