package br.com.xpinc.acquisition.base.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentAcquisitionFaqDetailBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ScrollView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return scrollViewColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ScrollView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ScrollView scrollView = this.IsEnabledMessageCompanion;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return scrollView;
    }
}
