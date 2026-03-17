package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentBuildTheDigitalAccountWithUsHorizontalBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ScrollView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return scrollViewIsEnabledMessage;
    }

    private ScrollView IsEnabledMessage() {
        ScrollView scrollView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            scrollView = this.ColorUtils;
            int i4 = 38 / 0;
        } else {
            scrollView = this.ColorUtils;
        }
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return scrollView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
