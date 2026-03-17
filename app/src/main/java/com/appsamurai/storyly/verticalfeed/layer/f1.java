package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.storylypresenter.storylylayer.l3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class f1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ h a;
    public final /* synthetic */ l3 b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        h.a(this.a, this.b, null, null, 6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h hVar, l3 l3Var) {
        super(0);
        this.a = hVar;
        this.b = l3Var;
    }
}
