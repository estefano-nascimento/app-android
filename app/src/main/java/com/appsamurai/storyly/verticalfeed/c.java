package com.appsamurai.storyly.verticalfeed;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Unit> {
    public final /* synthetic */ a a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        a aVar = this.a;
        KProperty<Object>[] kPropertyArr = a.k;
        if (aVar.c().getParent() != null) {
            com.appsamurai.storyly.verticalfeed.reelslist.p pVarC = this.a.c();
            pVarC.b.cancel();
            pVarC.b.removeAllListeners();
            this.a.c().animate().alpha(0.0f).setDuration(200L).setListener(new b(this.a));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(0);
        this.a = aVar;
    }
}
