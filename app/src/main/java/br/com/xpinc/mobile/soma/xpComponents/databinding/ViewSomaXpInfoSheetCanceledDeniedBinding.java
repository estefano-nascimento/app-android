package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpInfoSheetCanceledDeniedBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return linearLayoutColorUtils;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        throw null;
    }
}
