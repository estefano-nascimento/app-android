package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivitySuitabilityInfoBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RelativeLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return relativeLayoutColorUtilsCompanion;
    }

    private RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        RelativeLayout relativeLayout = this.FlutterError;
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return relativeLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
