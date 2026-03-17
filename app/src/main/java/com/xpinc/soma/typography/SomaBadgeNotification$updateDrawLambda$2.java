package com.xpinc.soma.typography;

import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SomaBadgeNotification$updateDrawLambda$2 extends AdaptedFunctionReference implements Function1<Canvas, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "");
        SomaBadgeNotification.ColorUtilsCompanion((SomaBadgeNotification) this.receiver, canvas2);
        return Unit.INSTANCE;
    }

    SomaBadgeNotification$updateDrawLambda$2(Object obj) {
        super(1, obj, SomaBadgeNotification.class, "drawPillBackground", "drawPillBackground(Landroid/graphics/Canvas;)Lkotlin/Unit;", 8);
    }
}
