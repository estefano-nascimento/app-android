package com.appsamurai.storyly.verticalfeed.group;

import android.view.MotionEvent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class i0 extends Lambda implements Function1<MotionEvent, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        com.appsamurai.storyly.verticalfeed.util.a actionManager$storyly_release = this.a.getActionManager$storyly_release();
        Intrinsics.checkNotNullParameter(new Pair(Integer.valueOf(this.a.d.j.getWidth()), Integer.valueOf(this.a.d.j.getHeight())), "");
        com.appsamurai.storyly.verticalfeed.util.b bVar = actionManager$storyly_release.a;
        if (bVar != null) {
            bVar.a(motionEvent2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(g gVar) {
        super(1);
        this.a = gVar;
    }
}
