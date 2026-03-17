package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class TwoTextButtonXpBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final FrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return frameLayoutIsEnabledMessage;
    }

    private FrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FrameLayout frameLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return frameLayout;
    }
}
