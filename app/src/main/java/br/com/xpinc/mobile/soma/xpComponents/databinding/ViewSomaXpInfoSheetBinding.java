package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpInfoSheetBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtils;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return linearLayout;
    }
}
