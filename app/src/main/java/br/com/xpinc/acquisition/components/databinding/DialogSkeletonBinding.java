package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class DialogSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final RelativeLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return relativeLayoutColorUtilsCompanion;
    }

    private RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        RelativeLayout relativeLayout = this.ColorUtils;
        int i4 = i2 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayout;
    }
}
