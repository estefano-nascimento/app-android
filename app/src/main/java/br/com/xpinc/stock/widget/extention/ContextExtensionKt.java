package br.com.xpinc.stock.widget.extention;

import android.content.Context;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/content/Context;", "", "p0", "Landroid/util/TypedValue;", "ColorUtilsCompanion", "(Landroid/content/Context;I)Landroid/util/TypedValue;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final TypedValue ColorUtilsCompanion(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = ColorUtilsCompanion + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return typedValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
