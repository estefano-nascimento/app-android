package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class NotifyXpBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return linearLayoutIsEnabledMessage;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}
