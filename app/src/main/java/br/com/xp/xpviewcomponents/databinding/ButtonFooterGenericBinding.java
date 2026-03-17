package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ButtonFooterGenericBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return linearLayout;
    }
}
