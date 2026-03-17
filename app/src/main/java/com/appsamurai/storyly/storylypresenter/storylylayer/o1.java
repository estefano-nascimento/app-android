package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.storylypresenter.storylylayer.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class o1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.setCurrentState$storyly_release(d0.a.LoadFailed);
        Function0<Unit> onLayerLoadFail$storyly_release = this.a.getOnLayerLoadFail$storyly_release();
        if (onLayerLoadFail$storyly_release != null) {
            onLayerLoadFail$storyly_release.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(d0 d0Var) {
        super(0);
        this.a = d0Var;
    }
}
