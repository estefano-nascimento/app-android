package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends Lambda implements Function0<Unit> {
    public final /* synthetic */ b a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        com.appsamurai.storyly.data.i0 i0Var = (com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(this.a.getStorylyGroupItems(), this.a.getSelectedStorylyGroupIndex());
        if (i0Var != null) {
            com.appsamurai.storyly.analytics.f.a(this.a.getStorylyTracker(), com.appsamurai.storyly.analytics.a.i, i0Var, i0Var.w, null, null, null, null, null, null, null, null, 2040);
            this.a.getOnDismissed$storyly_release().invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar) {
        super(0);
        this.a = bVar;
    }
}
