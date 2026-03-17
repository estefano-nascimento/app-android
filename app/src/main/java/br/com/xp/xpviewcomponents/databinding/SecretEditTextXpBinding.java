package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class SecretEditTextXpBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RelativeLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return relativeLayoutIsEnabledMessage;
    }

    private RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return relativeLayout;
    }
}
