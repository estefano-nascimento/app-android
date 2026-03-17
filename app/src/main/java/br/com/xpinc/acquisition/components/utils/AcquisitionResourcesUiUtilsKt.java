package br.com.xpinc.acquisition.components.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/content/Context;", "p0", "", "p1", "p2", "", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I", "Landroid/content/res/TypedArray;", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;Landroid/content/Context;II)Landroid/graphics/Typeface;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionResourcesUiUtilsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final int FlutterError(Context context, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            int iColorUtilsCompanion = ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context, str));
            int i4 = FlutterError + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iColorUtilsCompanion;
        } catch (Exception unused) {
            return ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context, str2));
        }
    }

    public static final Typeface ColorUtilsCompanion(TypedArray typedArray, Context context, int i, int i2) {
        Typeface typefaceColorUtils;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.checkNotNullParameter(typedArray, "");
            Intrinsics.checkNotNullParameter(context, "");
            typefaceColorUtils = ResourcesCompat.ColorUtils(context, typedArray.getResourceId(i, i2));
            int i5 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(typedArray, "");
            Intrinsics.checkNotNullParameter(context, "");
            typefaceColorUtils = ResourcesCompat.ColorUtils(context, typedArray.getResourceId(i, i2));
        }
        int i6 = IsEnabledMessageCompanion + 67;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return typefaceColorUtils;
        }
        throw null;
    }
}
