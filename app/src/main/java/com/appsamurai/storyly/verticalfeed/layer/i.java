package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends Lambda implements Function1<List<b3>, Unit> {
    public final /* synthetic */ h a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<b3> list) {
        List<b3> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "");
        h hVar = this.a;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            hVar.a((b3) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar) {
        super(1);
        this.a = hVar;
    }
}
