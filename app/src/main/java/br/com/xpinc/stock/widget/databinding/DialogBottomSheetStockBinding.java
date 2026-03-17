package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class DialogBottomSheetStockBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtils;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
