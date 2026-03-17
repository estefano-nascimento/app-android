package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        com.appsamurai.storyly.external.a aVar = this.a.A;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            aVar = null;
        }
        aVar.b();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(m mVar) {
        super(0);
        this.a = mVar;
    }
}
