package com.xpinc.soma.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u0010\u001a\u0019\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0014\u001a\u0019\u0010\u0007\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0013\u001a\u0019\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0014"}, d2 = {"Landroid/content/Context;", "", "p0", "Landroid/util/TypedValue;", "ToggleMessage", "(Landroid/content/Context;I)Landroid/util/TypedValue;", "", "IsEnabledMessage", "(Landroid/content/Context;)Ljava/lang/String;", "", "ColorUtilsCompanion", "(Landroid/content/Context;)Z", "Landroid/graphics/drawable/Drawable;", "FlutterError", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "(Landroid/content/Context;I)I", "", "ColorUtils", "(Landroid/content/Context;I)F", "(Landroid/content/Context;Ljava/lang/String;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    public static final TypedValue ToggleMessage(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue;
    }

    public static final String IsEnabledMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        String string = context.getResources().getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final boolean ColorUtilsCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "");
        return ((AccessibilityManager) systemService).isEnabled();
    }

    public static final Drawable FlutterError(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return ContextCompat.getDrawable(context, typedValue.resourceId);
    }

    public static final int IsEnabledMessageCompanion(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    public static final float ColorUtils(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    public static final int ColorUtilsCompanion(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        return ContextCompat.getColor(context, i);
    }

    public static final int ColorUtilsCompanion(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        return context.getResources().getIdentifier(str, TtmlNode.ATTR_TTS_COLOR, context.getPackageName());
    }

    public static final float IsEnabledMessage(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        return context.getResources().getDimension(i);
    }

    public static final int IsEnabledMessageCompanion(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }
}
