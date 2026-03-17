package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class CheckButtonSelectXpBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final View ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        View view = this.ColorUtils;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }
}
