package com.appsamurai.storyly.storylypresenter;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z extends FunctionReferenceImpl implements Function1<Pair<? extends Float, ? extends Float>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Float, ? extends Float> pair) {
        Pair<? extends Float, ? extends Float> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "");
        m.a((m) this.receiver, pair2);
        return Unit.INSTANCE;
    }

    public z(Object obj) {
        super(1, obj, m.class, "onSwipeUp", "onSwipeUp(Lkotlin/Pair;)V", 0);
    }
}
