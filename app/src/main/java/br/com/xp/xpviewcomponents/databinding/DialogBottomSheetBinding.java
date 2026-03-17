package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogBottomSheetBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        LinearLayout linearLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 92 / 0;
        } else {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
