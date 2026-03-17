package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPButton;

/* JADX INFO: loaded from: classes6.dex */
public final class LoginLegacyItemKeyBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPButton ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPButton xPButtonIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPButtonIsEnabledMessage;
    }

    private XPButton IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
