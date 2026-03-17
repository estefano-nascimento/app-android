package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanContractsListActivityBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayoutCompat ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        LinearLayoutCompat linearLayoutCompatColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return linearLayoutCompatColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private LinearLayoutCompat ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
