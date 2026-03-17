package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.storylypresenter.m;
import com.appsamurai.storyly.storylypresenter.storylyheader.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = this.a;
        if (mVar.e == m.a.Started) {
            a.c cVar = mVar.getStorylyHeaderView().d;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cVar = null;
            }
            cVar.l();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(m mVar) {
        super(0);
        this.a = mVar;
    }
}
