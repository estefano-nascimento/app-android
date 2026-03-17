package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class SettlementPreviewActivityBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return linearLayoutIsEnabledMessage;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.ColorUtils;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}
