package br.com.xp.xpviewcomponents.databinding;

import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemRadioBinding implements ViewBinding {
    public static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 9995653;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        ColorUtils = iUptimeMillis;
        return iUptimeMillis;
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
