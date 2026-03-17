package com.appsamurai.storyly.storyly_flutter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u000e"}, d2 = {"", "dpValue", "dpToPixel", "(I)I", "Landroid/content/Context;", "context", "", "name", "Landroid/graphics/drawable/Drawable;", "getDrawable", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "fontName", "Landroid/graphics/Typeface;", "getTypeface", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;", "getTypefaceOrNull"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class UtilKt {
    public static final int dpToPixel(int i) {
        return (int) (i * (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static final Typeface getTypefaceOrNull(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        if (str == null) {
            return null;
        }
        try {
            return Typeface.createFromAsset(context.getAssets(), str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Typeface getTypeface(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Typeface typefaceOrNull = getTypefaceOrNull(context, str);
        if (typefaceOrNull != null) {
            return typefaceOrNull;
        }
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "");
        return typeface;
    }

    public static final Drawable getDrawable(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        if (str == null) {
            return null;
        }
        return ContextCompat.getDrawable(context, context.getResources().getIdentifier(str, "drawable", context.getPackageName()));
    }
}
