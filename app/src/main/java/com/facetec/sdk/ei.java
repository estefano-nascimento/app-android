package com.facetec.sdk;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ei {
    private final Field a;

    public ei(Field field) {
        this.a = (Field) Objects.requireNonNull(field);
    }

    public final String toString() {
        return this.a.toString();
    }
}
