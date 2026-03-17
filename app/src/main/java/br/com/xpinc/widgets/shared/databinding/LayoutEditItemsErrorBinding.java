package br.com.xpinc.widgets.shared.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class LayoutEditItemsErrorBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ScrollView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ScrollView scrollViewIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            scrollViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 87 / 0;
        } else {
            scrollViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return scrollViewIsEnabledMessageCompanion;
    }

    private ScrollView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ScrollView scrollView = this.ColorUtils;
        int i5 = i2 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return scrollView;
    }
}
