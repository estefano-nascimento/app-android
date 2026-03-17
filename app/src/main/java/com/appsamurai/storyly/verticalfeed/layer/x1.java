package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class x1 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public static final x1 a = new x1();

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        Iterator<T> it = map2.values().iterator();
        while (it.hasNext()) {
            ((b3) it.next()).c();
        }
        return Unit.INSTANCE;
    }

    public x1() {
        super(1);
    }
}
