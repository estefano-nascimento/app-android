package com.appsamurai.storyly.verticalfeed.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class w1 extends Lambda implements Function1<List<b3>, Unit> {
    public final /* synthetic */ Canvas a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<b3> list) {
        List<b3> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "");
        Canvas canvas = this.a;
        for (b3 b3Var : list2) {
            Bitmap currentBitmap$storyly_release = b3Var.getCurrentBitmap$storyly_release();
            if (currentBitmap$storyly_release != null) {
                ViewGroup.LayoutParams layoutParams = b3Var.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                float f = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
                ViewGroup.LayoutParams layoutParams2 = b3Var.getLayoutParams();
                if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams2 = null;
                }
                canvas.drawBitmap(currentBitmap$storyly_release, f, ((ViewGroup.MarginLayoutParams) layoutParams2) != null ? r1.topMargin : 0, (Paint) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(Canvas canvas) {
        super(1);
        this.a = canvas;
    }
}
