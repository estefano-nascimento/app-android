package com.appsamurai.storyly.util;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final <T> T a(List<? extends T> list, Integer num) {
        Intrinsics.checkNotNullParameter(list, "");
        if (num != null && new IntRange(0, CollectionsKt.getLastIndex(list)).contains(num.intValue())) {
            return list.get(num.intValue());
        }
        return null;
    }
}
