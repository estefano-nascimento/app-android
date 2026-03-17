package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class TableViewRowHeaderLayoutBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i3 + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
