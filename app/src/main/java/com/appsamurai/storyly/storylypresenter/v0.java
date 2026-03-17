package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.storylypresenter.storylyfooter.a;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends Lambda implements Function1<List<? extends Pair<? extends Integer, ? extends Float>>, Unit> {
    public final /* synthetic */ m a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends Pair<? extends Integer, ? extends Float>> list) {
        List<? extends Pair<? extends Integer, ? extends Float>> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "");
        com.appsamurai.storyly.storylypresenter.storylyfooter.a storylyFooterView = this.a.getStorylyFooterView();
        Intrinsics.checkNotNullParameter(list2, "");
        a.C0187a c0187a = storylyFooterView.c;
        if (c0187a != 0) {
            c0187a.a((List<Pair<Integer, Float>>) list2);
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m mVar) {
        super(1);
        this.a = mVar;
    }
}
