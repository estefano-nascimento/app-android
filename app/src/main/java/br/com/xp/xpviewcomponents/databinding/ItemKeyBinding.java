package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPButton;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemKeyBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPButton IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        XPButton xPButtonColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return xPButtonColorUtils;
    }

    private XPButton ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPButton xPButton = this.IsEnabledMessage;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return xPButton;
    }
}
