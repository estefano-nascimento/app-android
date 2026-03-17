package androidx.core.view;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class MarginLayoutParamsCompat {
    @Deprecated
    public static int ColorUtilsCompanion(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    @Deprecated
    public static int IsEnabledMessage(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    @Deprecated
    public static void IsEnabledMessageCompanion(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.setMarginStart(i);
    }

    @Deprecated
    public static void ColorUtilsCompanion(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.setMarginEnd(i);
    }

    private MarginLayoutParamsCompat() {
    }
}
