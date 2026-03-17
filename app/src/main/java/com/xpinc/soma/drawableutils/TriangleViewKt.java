package com.xpinc.soma.drawableutils;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/drawableutils/TriangleView;", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "(Lcom/xpinc/soma/drawableutils/TriangleView;)Landroid/graphics/drawable/Drawable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TriangleViewKt {
    public static final Drawable IsEnabledMessage(TriangleView triangleView) {
        Intrinsics.checkNotNullParameter(triangleView, "");
        return UtilsKt.ColorUtilsCompanion(triangleView, triangleView.getTriangleBaseSize(), triangleView.getTriangleHeightSize());
    }
}
