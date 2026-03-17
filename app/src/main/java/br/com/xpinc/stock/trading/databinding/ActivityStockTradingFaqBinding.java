package br.com.xpinc.stock.trading.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityStockTradingFaqBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ScrollView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ScrollView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ScrollView scrollView = this.ColorUtils;
        int i4 = i3 + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return scrollView;
    }
}
