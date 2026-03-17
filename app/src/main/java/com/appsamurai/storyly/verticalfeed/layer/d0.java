package com.appsamurai.storyly.verticalfeed.layer;

import com.appsamurai.storyly.verticalfeed.layer.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ h a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.setCurrentState$storyly_release(h.a.LoadFailed);
        Function0<Unit> onLayerLoadFail$storyly_release = this.a.getOnLayerLoadFail$storyly_release();
        if (onLayerLoadFail$storyly_release != null) {
            onLayerLoadFail$storyly_release.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h hVar) {
        super(0);
        this.a = hVar;
    }
}
