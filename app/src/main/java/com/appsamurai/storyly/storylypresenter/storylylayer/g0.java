package com.appsamurai.storyly.storylypresenter.storylylayer;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends Lambda implements Function1<List<? extends Pair<? extends Integer, ? extends Float>>, Unit> {
    public final /* synthetic */ d0 a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends Pair<? extends Integer, ? extends Float>> list) {
        List<? extends Pair<? extends Integer, ? extends Float>> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "");
        Function1<List<Pair<Integer, Float>>, Unit> onMetadataPartsReady$storyly_release = this.a.getOnMetadataPartsReady$storyly_release();
        if (onMetadataPartsReady$storyly_release != 0) {
            onMetadataPartsReady$storyly_release.invoke(list2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(d0 d0Var) {
        super(1);
        this.a = d0Var;
    }
}
