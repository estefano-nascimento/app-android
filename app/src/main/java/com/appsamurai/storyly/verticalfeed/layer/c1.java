package com.appsamurai.storyly.verticalfeed.layer;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import com.appsamurai.storyly.storylypresenter.storylylayer.f3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ h a;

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
    public c1(h hVar) {
        super(0);
        this.a = hVar;
    }
}
