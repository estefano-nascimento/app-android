package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class z1 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public final /* synthetic */ long a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        Collection<b3> collectionValues = map2.values();
        long j = this.a;
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((b3) it.next()).b(j);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(long j) {
        super(1);
        this.a = j;
    }
}
