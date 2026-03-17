package com.xpinc.soma.typography;

import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SomaBadgeNotification$updateDrawLambda$1 extends FunctionReferenceImpl implements Function1<Canvas, Unit> {
    public final void ColorUtils(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        SomaBadgeNotification.IsEnabledMessageCompanion((SomaBadgeNotification) this.receiver, canvas);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Canvas canvas) {
        ColorUtils(canvas);
        return Unit.INSTANCE;
    }

    SomaBadgeNotification$updateDrawLambda$1(Object obj) {
        super(1, obj, SomaBadgeNotification.class, "drawCircleBackground", "drawCircleBackground(Landroid/graphics/Canvas;)V", 0);
    }
}
