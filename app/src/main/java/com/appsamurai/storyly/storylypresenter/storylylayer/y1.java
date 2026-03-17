package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class y1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(this.a)) {
            if (view instanceof f3) {
                ((f3) view).k();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(d0 d0Var) {
        super(0);
        this.a = d0Var;
    }
}
