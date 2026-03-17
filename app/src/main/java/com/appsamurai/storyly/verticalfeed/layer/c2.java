package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c2 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.data.q0 a;
    public final /* synthetic */ h b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        b3 b3Var = map2.get(this.a.i);
        if (b3Var != null) {
            h hVar = this.b;
            b3Var.f();
            hVar.removeView(b3Var);
        }
        map2.remove(this.a.i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(com.appsamurai.storyly.data.q0 q0Var, h hVar) {
        super(1);
        this.a = q0Var;
        this.b = hVar;
    }
}
