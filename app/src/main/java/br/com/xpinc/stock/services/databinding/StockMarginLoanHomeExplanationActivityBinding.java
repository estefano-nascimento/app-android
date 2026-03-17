package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanHomeExplanationActivityBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return linearLayoutFlutterError;
        }
        throw null;
    }

    private LinearLayout FlutterError() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            linearLayout = this.IsEnabledMessage;
            int i4 = 76 / 0;
        } else {
            linearLayout = this.IsEnabledMessage;
        }
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
