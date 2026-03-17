package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CheckButtonXpBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View view = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return view;
    }
}
