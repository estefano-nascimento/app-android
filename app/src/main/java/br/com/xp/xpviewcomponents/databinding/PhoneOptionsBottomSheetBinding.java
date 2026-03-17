package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class PhoneOptionsBottomSheetBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
