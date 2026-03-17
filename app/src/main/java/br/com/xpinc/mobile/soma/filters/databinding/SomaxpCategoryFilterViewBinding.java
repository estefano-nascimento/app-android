package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpCategoryFilterViewBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final HorizontalScrollView ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        HorizontalScrollView horizontalScrollViewIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return horizontalScrollViewIsEnabledMessage;
        }
        throw null;
    }

    private HorizontalScrollView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        HorizontalScrollView horizontalScrollView = this.ColorUtilsCompanion;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return horizontalScrollView;
        }
        throw null;
    }
}
