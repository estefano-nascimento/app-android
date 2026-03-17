package com.fasterxml.jackson.annotation;

/* JADX INFO: loaded from: classes4.dex */
public enum PropertyAccessor {
    GETTER,
    SETTER,
    CREATOR,
    FIELD,
    IS_GETTER,
    NONE,
    ALL;

    public final boolean setterEnabled() {
        return this == SETTER || this == ALL;
    }

    public final boolean isGetterEnabled() {
        return this == IS_GETTER || this == ALL;
    }

    public final boolean getterEnabled() {
        return this == GETTER || this == ALL;
    }

    public final boolean fieldEnabled() {
        return this == FIELD || this == ALL;
    }

    public final boolean creatorEnabled() {
        return this == CREATOR || this == ALL;
    }
}
