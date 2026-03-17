package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentGetStartedWithPageHorizontalBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ScrollView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ScrollView scrollViewColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return scrollViewColorUtils;
    }

    private ScrollView ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ScrollView scrollView = this.FlutterError;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return scrollView;
    }
}
