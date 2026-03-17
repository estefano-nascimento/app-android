package com.appsamurai.storyly.verticalfeed.group;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class v extends Lambda implements Function1<List<? extends Pair<? extends Integer, ? extends Float>>, Unit> {
    public static final v a = new v();

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends Pair<? extends Integer, ? extends Float>> list) {
        Intrinsics.checkNotNullParameter(list, "");
        return Unit.INSTANCE;
    }

    public v() {
        super(1);
    }
}
