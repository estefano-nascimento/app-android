package com.appsamurai.storyly.storylypresenter;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ m a;
    public final /* synthetic */ Context b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = this.a;
        com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.m, mVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        if (!com.appsamurai.storyly.util.h.b(this.b)) {
            this.a.c();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(m mVar, Context context) {
        super(0);
        this.a = mVar;
        this.b = context;
    }
}
