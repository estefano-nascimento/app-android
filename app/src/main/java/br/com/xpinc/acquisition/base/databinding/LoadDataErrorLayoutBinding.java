package br.com.xpinc.acquisition.base.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class LoadDataErrorLayoutBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RelativeLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return relativeLayoutColorUtilsCompanion;
    }

    private RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
