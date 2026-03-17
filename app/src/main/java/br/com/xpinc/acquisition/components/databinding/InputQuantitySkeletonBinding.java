package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class InputQuantitySkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final RelativeLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutColorUtils;
    }

    private RelativeLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }
}
