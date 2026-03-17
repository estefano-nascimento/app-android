package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPButton;

/* JADX INFO: loaded from: classes6.dex */
public final class LoginLegacyItemKeyOutlineBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final XPButton IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPButton xPButtonIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return xPButtonIsEnabledMessage;
        }
        throw null;
    }

    private XPButton IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPButton xPButton = this.IsEnabledMessage;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return xPButton;
        }
        throw null;
    }
}
