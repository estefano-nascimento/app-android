package br.com.xpinc.stock.commons.extensions;

import android.content.res.TypedArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/res/TypedArray;", "", "p0", "", "p1", "ColorUtils", "(Landroid/content/res/TypedArray;ID)D"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TypedArrayExtensionsKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final double ColorUtils(TypedArray typedArray, int i, double d) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(typedArray, "");
        try {
            String string = typedArray.getString(i);
            if (string == null) {
                int i5 = ColorUtils + 47;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    String.valueOf(d);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                string = String.valueOf(d);
            }
            return Double.parseDouble(string);
        } catch (Exception unused) {
            return d;
        }
    }
}
