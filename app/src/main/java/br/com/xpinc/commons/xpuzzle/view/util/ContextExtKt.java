package br.com.xpinc.commons.xpuzzle.view.util;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/content/Context;", "", "p0", "", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final int ColorUtils(Context context, String str) {
        int identifier;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            int i3 = 17 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        }
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return identifier;
    }
}
