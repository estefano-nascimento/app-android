package com.appsamurai.storyly.storylypresenter.storylylayer;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends Lambda implements Function1<List<b3>, Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<b3> list) {
        List<b3> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "");
        d0 d0Var = this.a;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            d0Var.a((b3) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d0 d0Var) {
        super(1);
        this.a = d0Var;
    }
}
