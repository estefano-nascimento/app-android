package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentAutomaticDebitsRicoBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final ScrollView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return scrollViewFlutterError;
        }
        throw null;
    }

    private ScrollView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ScrollView scrollView = this.FlutterError;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return scrollView;
    }
}
