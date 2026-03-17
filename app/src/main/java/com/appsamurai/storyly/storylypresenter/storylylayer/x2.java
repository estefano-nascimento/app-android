package com.appsamurai.storyly.storylypresenter.storylylayer;

import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class x2 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public static final x2 a = new x2();

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        Iterator<T> it = map2.values().iterator();
        while (it.hasNext()) {
            ((b3) it.next()).h();
        }
        return Unit.INSTANCE;
    }

    public x2() {
        super(1);
    }
}
