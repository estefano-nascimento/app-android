package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class LoginLegacyItemCardExpandableLightBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final LinearLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ColorUtils;
        int i5 = i2 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
