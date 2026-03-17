package com.appsamurai.storyly.storylypresenter;

import android.view.MotionEvent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends Lambda implements Function1<MotionEvent, Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        a actionManager$storyly_release = this.a.getActionManager$storyly_release();
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(this.a.d.k.getWidth()), Integer.valueOf(this.a.d.k.getHeight()));
        Intrinsics.checkNotNullParameter(pair, "");
        actionManager$storyly_release.a = pair;
        o1 o1Var = actionManager$storyly_release.d;
        if (o1Var != null) {
            o1Var.a(motionEvent2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m mVar) {
        super(1);
        this.a = mVar;
    }
}
