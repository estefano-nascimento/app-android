package com.appsamurai.storyly.util.ui;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static /* synthetic */ GradientDrawable a(View view, int i, float f, Integer num, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return a(view, i, f, num, i2);
    }

    public static final GradientDrawable a(View view, int i, float f, Integer num, int i2) {
        Intrinsics.checkNotNullParameter(view, "");
        return a(view, i, f, f, f, f, num, i2);
    }

    public static final GradientDrawable a(View view, int i, float f, float f2, float f3, float f4, Integer num, int i2) {
        Intrinsics.checkNotNullParameter(view, "");
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(view.getContext(), R.drawable.st_default_interactive_bg);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i);
            if (num != null) {
                gradientDrawable.setStroke(i2, num.intValue());
            }
            gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }
}
