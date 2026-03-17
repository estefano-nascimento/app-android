package com.appsamurai.storyly.storylypresenter.storylylayer;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class z2 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.data.q0 a;
    public final /* synthetic */ d0 b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        b3 b3Var = map2.get(this.a.i);
        if (b3Var != null) {
            d0 d0Var = this.b;
            b3Var.f();
            d0Var.removeView(b3Var);
        }
        map2.remove(this.a.i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(com.appsamurai.storyly.data.q0 q0Var, d0 d0Var) {
        super(1);
        this.a = q0Var;
        this.b = d0Var;
    }
}
