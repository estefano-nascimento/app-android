package com.appsamurai.storyly.data.managers.processing;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        g.a(this.a, f.ClientAutomatedShoppableUpdate, null, null, 6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar) {
        super(0);
        this.a = gVar;
    }
}
