package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class SimpleTitleDescriptionSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final RelativeLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtils = ColorUtils();
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayoutColorUtils;
        }
        throw null;
    }

    private RelativeLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtils;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
