package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpInfoSheetParagraphBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return linearLayoutColorUtils;
        }
        throw null;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
