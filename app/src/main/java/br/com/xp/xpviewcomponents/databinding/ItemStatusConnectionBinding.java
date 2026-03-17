package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemStatusConnectionBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i3 = ColorUtils + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutFlutterError;
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
