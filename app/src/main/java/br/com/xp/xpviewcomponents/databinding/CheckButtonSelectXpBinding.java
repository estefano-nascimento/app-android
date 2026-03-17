package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CheckButtonSelectXpBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final View FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        View view = this.FlutterError;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }
}
