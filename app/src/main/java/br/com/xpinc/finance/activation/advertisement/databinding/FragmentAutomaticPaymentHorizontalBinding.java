package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentAutomaticPaymentHorizontalBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ScrollView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return scrollViewColorUtils;
    }

    private ScrollView ColorUtils() {
        ScrollView scrollView;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            scrollView = this.ColorUtils;
            int i4 = 67 / 0;
        } else {
            scrollView = this.ColorUtils;
        }
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return scrollView;
    }
}
