package com.appsamurai.storyly.storylylist;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends Lambda implements Function0<Unit> {
    public final /* synthetic */ q a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        q.a(this.a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar) {
        super(0);
        this.a = qVar;
    }
}
