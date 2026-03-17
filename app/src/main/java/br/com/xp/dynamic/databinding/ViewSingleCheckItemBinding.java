package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewSingleCheckItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RelativeLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutColorUtilsCompanion;
    }

    private RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        RelativeLayout relativeLayout = this.IsEnabledMessage;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
